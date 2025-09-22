import combat.SystemeCombat;
import personnages.Heros;
import personnages.Villageois;
import personnages.IronGolem;

import ennemis.Ennemi;
import ennemis.SbireZombie;
import ennemis.BossEnderDragon;
import ennemis.BossWither;
import ennemis.BossWarden;

import objets.Consommable;
import objets.Arme;
import objets.Ressource;
import objets.InventairePleinException;
import utilitaires.Couleurs;
import utilitaires.Entree;
import utilitaires.AleaUtils;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        intro();

        Heros heros = new Heros("Steve");


        heros.ajouterAllie(new Villageois());
        heros.ajouterAllie(new IronGolem());

        
        try {
            heros.getInventaire().ajouter(new Consommable("Potion de soin", Consommable.Type.SOIN, 30), 3);
            heros.getInventaire().ajouter(new Consommable("Potion de dégâts", Consommable.Type.DEGATS, 25), 2);
            heros.getInventaire().ajouter(new Arme("Épée en diamant", 7), 1);
        } catch (InventairePleinException e) {
            System.out.println(Couleurs.colorer(e.getMessage(), Couleurs.JAUNE));
        }

        boolean jouer = true;
        while (jouer) {

            afficherMenu();


            int c = Entree.lireEntier("> Choix:", 1, 5);

            switch (c) {
                case 1 -> actionMiner(heros); // Aller miner
                case 2 -> heros.afficherEquipeEtInventaire();
                case 3 -> {
                    System.out.println(Couleurs.colorer("\"Préparez vos épées !\"", Couleurs.VIOLET));
                    List<Ennemi> foes = new ArrayList<>();
                    foes.add(new SbireZombie("Zombie 1"));
                    foes.add(new SbireZombie("Zombie 2"));
                    boolean win = SystemeCombat.combattre(heros, foes);
                    if (win) heros.monteeDeNiveau();
                    heros.afficherBilan();
                }
                case 4 -> {
                    System.out.println(Couleurs.colorer("\"On part au combat !\"", Couleurs.VIOLET));
                    System.out.println("Quel boss ? 1) Ender Dragon  2) Wither  3) Warden");
                    int b = Entree.lireEntier("> Choix:", 1, 3);
                    List<Ennemi> boss = new ArrayList<>();
                    switch (b) {
                        case 1 -> boss.add(new BossEnderDragon());
                        case 2 -> boss.add(new BossWither());
                        case 3 -> boss.add(new BossWarden());
                    }
                    boolean win = SystemeCombat.combattre(heros, boss);
                    if (win) heros.monteeDeNiveau();
                    heros.afficherBilan();
                }
                case 5 -> {
                    jouer = false;
                    System.out.println(Couleurs.colorer("Bonne mine, aventurier !", Couleurs.CYAN));
                }
            }
        }
    }


    private static void intro() {
        System.out.println(Couleurs.BLEU +
                "\n╔════════════════ MINECRAFT RPG ════════════════╗" + Couleurs.RESET);
        System.out.println(Couleurs.CYAN +
                "  Vous arrivez près d'un village assiégé la nuit.\n" +
                "  Entre deux raids, vous pouvez descendre à la mine,\n" +
                "  renforcer votre équipement et traquer les monstres." + Couleurs.RESET);
        System.out.println(Couleurs.BLEU +
                "╚═══════════════════════════════════════════════╝" + Couleurs.RESET);
    }

    private static void afficherMenu() {
        System.out.println(Couleurs.BLEU + "\n╔══════════════ MENU ═══════════════╗" + Couleurs.RESET);
        System.out.println(" " + Couleurs.JAUNE + "1" + Couleurs.RESET + ") Aller miner");
        System.out.println(" " + Couleurs.JAUNE + "2" + Couleurs.RESET + ") Afficher équipe & inventaire");
        System.out.println(" " + Couleurs.JAUNE + "3" + Couleurs.RESET + ") Affronter une horde de zombies");
        System.out.println(" " + Couleurs.JAUNE + "4" + Couleurs.RESET + ") Affronter un boss (Ender Dragon / Wither / Warden)");
        System.out.println(" " + Couleurs.JAUNE + "5" + Couleurs.RESET + ") Quitter");
        System.out.println(Couleurs.BLEU + "╚════════════════════════════════════╝" + Couleurs.RESET);
    }

    // ---------- Action : Aller miner des minérais aléatoire ----------
    private static void actionMiner(Heros heros) {
        System.out.println(Couleurs.colorer("\n⛏ EXPÉDITION MINIÈRE", Couleurs.CYAN));

        int coupsDePioche = AleaUtils.entre(1, 3);
        for (int i = 0; i < coupsDePioche; i++) {
            Ressource minerai = tirerMineraiAleatoire();
            int qte = AleaUtils.entre(1, 3);

            try {
                heros.getInventaire().ajouter(minerai, qte);
                System.out.println(Couleurs.colorer(
                        "• Vous trouvez " + qte + " x " + minerai.getNom(), Couleurs.VERT));
            } catch (InventairePleinException e) {
                System.out.println(Couleurs.colorer(e.getMessage(), Couleurs.JAUNE));
                break;
            }
        }
    }

    private static Ressource tirerMineraiAleatoire() {
        String[] noms  = {"Charbon", "Minerai de fer", "Minerai d'or", "Redstone",
                "Lapis-lazuli", "Émeraude", "Diamant"};
        int[] poids    = {30,        25,              15,              12,
                8,            6,           4};

        int total = 0; for (int p : poids) total += p;
        int r = AleaUtils.entre(1, total);
        int acc = 0;
        for (int i = 0; i < poids.length; i++) {
            acc += poids[i];
            if (r <= acc) return new Ressource(noms[i]);
        }
        return new Ressource("Charbon");
    }
}
