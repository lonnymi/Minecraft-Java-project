package combat;

import personnages.Allie;
import personnages.Personnage;
import personnages.Heros;
import ennemis.Ennemi;
import utilitaires.Couleurs;
import utilitaires.AleaUtils;

import java.util.ArrayList;
import java.util.List;

public class SystemeCombat {

    public static boolean combattre(Heros heros, List<Ennemi> ennemis) {
        System.out.println(Couleurs.colorer("\n COMBAT ENGAGÉ ", Couleurs.BLEU));

        while (heros.estVivant() && ennemis.stream().anyMatch(Personnage::estVivant)) {


            System.out.println(Couleurs.colorer("\nAlliés:", Couleurs.CYAN));
            System.out.println(heros.ligneStats(true));
            heros.getAllies().forEach(a -> System.out.println(a.ligneStats(true)));

            System.out.println(Couleurs.colorer("\nEnnemis:", Couleurs.VIOLET));
            ennemis.forEach(e -> System.out.println(e.ligneStats(false)));


            System.out.println(Couleurs.colorer("\nVotre tour:", Couleurs.JAUNE));
            System.out.println("1) Attaquer  2) Utiliser un objet  3) Passer");
            int choix = utilitaires.Entree.lireEntier("> Choix:", 1, 3);

            switch (choix) {
                case 1 -> {
                    Ennemi cible = choisirEnnemiVivant(ennemis);
                    if (cible != null) heros.attaqueDeBase(cible);
                }
                case 2 -> {
                    if (heros.getInventaire().estVide()) {
                        System.out.println(Couleurs.colorer("Inventaire vide.", Couleurs.JAUNE));
                    } else {
                        var liste = heros.getInventaire().objetsTriesParNom();
                        for (int i = 0; i < liste.size(); i++) {
                            System.out.println((i + 1) + ") " + liste.get(i).getNom());
                        }
                        int idx = utilitaires.Entree.lireEntier("Quel objet utiliser ?", 1, liste.size());
                        Ennemi cible = choisirEnnemiVivant(ennemis);
                        boolean utilise = heros.utiliserObjetParIndex(idx, cible);
                        if (!utilise) System.out.println(Couleurs.colorer("Impossible d'utiliser cet objet.", Couleurs.JAUNE));
                    }
                }
                case 3 -> System.out.println("Vous observez la situation");
            }


            List<Thread> threads = new ArrayList<>();
            for (Allie allie : heros.getAllies()) {
                if (!allie.estVivant()) continue;
                Thread t = new Thread(() -> {
                    Ennemi tgd = choisirEnnemiVivant(ennemis);
                    if (tgd != null) allie.attaqueDeBase(tgd);
                });
                threads.add(t);
                t.start();
            }
            for (Thread t : threads) {
                try { t.join(); } catch (InterruptedException ignored) {}
            }


            for (Ennemi e : ennemis) {
                if (!e.estVivant()) continue;
                int qui = AleaUtils.entre(0, heros.getAllies().size());
                if (qui == 0 || heros.getAllies().isEmpty()) {
                    e.attaqueDeBase(heros);
                } else {
                    Allie cible = heros.getAllies().get(qui - 1);
                    if (cible.estVivant()) e.attaqueDeBase(cible);
                    else e.attaqueDeBase(heros);
                }
            }
        }

        boolean victoire = heros.estVivant();
        System.out.println(Couleurs.colorer(victoire ? "\nVictoire !" : "\nDéfaite", victoire ? Couleurs.VERT : Couleurs.ROUGE));
        return victoire;
    }

    private static Ennemi choisirEnnemiVivant(List<Ennemi> ennemis) {
        return ennemis.stream().filter(Personnage::estVivant).findAny().orElse(null);
    }
}