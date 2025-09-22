package personnages;

import objets.Inventaire;
import objets.Objet;
import objets.Arme;
import utilitaires.Couleurs;

import java.util.*;

public class Heros extends Personnage {
    private final Inventaire inventaire = new Inventaire(8);
    private final List<Allie> allies = new ArrayList<>();
    private final Map<String, Integer> stats = new HashMap<>();



    private Arme arme;

    public Heros(String nom) {
        super(nom, 120, 18, 6);
        stats.put("degatsInfliges", 0);
        stats.put("degatsSubis", 0);
    }

    public Inventaire getInventaire() { return inventaire; }
    public List<Allie> getAllies() { return allies; }
    public Map<String, Integer> getStats() { return stats; }

    public void equiperArme(Arme arme) {
        this.arme = arme;
    }

    public Arme getArme() { return arme; }

    @Override
    public int getAttaqueEffective() {
        int bonus = (arme != null) ? arme.getBonusAttaque() : 0;
        return super.attaque + bonus;
    }
    @Override
    public void subirDegats(int brut) {
        int avant = this.pv;
        super.subirDegats(brut);
        stats.merge("degatsSubis", avant - this.pv, Integer::sum);
    }

    @Override
    public void attaqueDeBase(Personnage cible) {
        int avant = (cible != null) ? cible.getPv() : 0;
        super.attaqueDeBase(cible);
        if (cible != null) {
            stats.merge("degatsInfliges", avant - cible.getPv(), Integer::sum);
        }
    }

    public void ajouterAllie(Allie allie) {
        allies.add(allie);
        System.out.println(Couleurs.colorer(allie.getNom() + " rejoint votre équipe !", Couleurs.CYAN));
    }

    public void afficherEquipeEtInventaire() {
        System.out.println(Couleurs.colorer("\n ÉQUIPE ", Couleurs.BLEU));
        System.out.println(ligneStats(true));
        allies.forEach(a -> System.out.println(a.ligneStats(true)));

        System.out.println(Couleurs.colorer("\n INVENTAIRE ", Couleurs.BLEU));
        inventaire.entreesTrieesParNom().forEach(e ->
                System.out.println("• " + e.getKey().getNom() + " x" + e.getValue())
        );
    }

    public boolean utiliserObjetParIndex(int idx, Personnage cible) {
        List<Objet> obj = inventaire.objetsTriesParNom();
        if (idx < 1 || idx > obj.size()) return false;
        Objet o = obj.get(idx - 1);

        if (!o.estConsommable()) {
            o.appliquer(this, cible); // équipe l’arme, l’objet reste dans l’inventaire
            return true;
        }

        boolean ok = inventaire.consommer(o);
        if (ok) {
            o.appliquer(this, cible);
        }
        return ok;
    }


    public void monteeDeNiveau() {
        this.pvMax += 10;
        this.attaque += 2;
        this.defense += 1;
        this.pv = pvMax;
        System.out.println(Couleurs.colorer("Vous gagnez un niveau ! Stats + (PV+10, ATQ+2, DEF+1)", Couleurs.VERT));
    }

    public void afficherBilan() {
        System.out.println(Couleurs.colorer("\n BILAN DU COMBAT ", Couleurs.BLEU));
        System.out.println("Dégâts infligés : " + stats.get("degatsInfliges"));
        System.out.println("Dégâts subis    : " + stats.get("degatsSubis"));
        System.out.println(Couleurs.colorer("\nInventaire (trié):", Couleurs.BLEU));
        inventaire.objetsTriesParNom().forEach(it -> System.out.println("• " + it.getNom()));
    }
}