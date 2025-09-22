package personnages;

import utilitaires.Couleurs;

public abstract class Personnage {
    protected String nom;
    protected int pvMax;
    protected int pv;
    protected int attaque;
    protected int defense;
    protected boolean vivant = true;

    public Personnage(String nom, int pvMax, int attaque, int defense) {
        this.nom = nom;
        this.pvMax = pvMax;
        this.pv = pvMax;
        this.attaque = attaque;
        this.defense = defense;
    }

    public String getNom() { return nom; }
    public int getPv() { return pv; }
    public int getPvMax() { return pvMax; }
    public int getAttaque() { return attaque; }
    public int getDefense() { return defense; }
    public boolean estVivant() { return vivant; }

    public void soigner(int montant) {
        if (!vivant) return;
        pv = Math.min(pvMax, pv + montant);
        System.out.println(Couleurs.colorer(nom + " récupère " + montant + " PV (" + pv + "/" + pvMax + ")", Couleurs.VERT));
    }

    public void subirDegats(int brut) {
        if (!vivant) return;
        int degats = Math.max(0, brut - defense);
        pv -= degats;
        System.out.println(Couleurs.colorer(nom + " subit " + degats + " dégâts (" + Math.max(0, pv) + "/" + pvMax + ")", Couleurs.ROUGE));
        if (pv <= 0) {
            vivant = false;
            pv = 0;
            System.out.println(Couleurs.colorer(nom + " est K.O.!", Couleurs.VIOLET));
        }
    }
    public int getAttaqueEffective() { return attaque; }

    public void attaqueDeBase(Personnage cible) {
        System.out.println(nom + " attaque " + cible.getNom() + " !");

        cible.subirDegats(getAttaqueEffective());
    }

    public String ligneStats(boolean majuscule) {
        String ligne = String.format("%s [PV %d/%d | ATQ %d | DEF %d]", nom, pv, pvMax, attaque, defense);
        return majuscule ? ligne.toUpperCase() : ligne.toLowerCase();
    }
}