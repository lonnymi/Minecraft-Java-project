package objets;

import personnages.Heros;
import personnages.Personnage;
import utilitaires.Couleurs;

public class Arme implements Objet {
    private final String nom;
    private final int bonusAttaque;

    public Arme(String nom, int bonusAttaque) {
        this.nom = nom;
        this.bonusAttaque = bonusAttaque;
    }

    @Override
    public String getNom() { return nom; }

    public int getBonusAttaque() { return bonusAttaque; }


    @Override
    public void appliquer(Heros soi, Personnage cible) {
        soi.equiperArme(this);
        System.out.println(Couleurs.colorer(soi.getNom() + " équipe " + nom + " (ATQ +" + bonusAttaque + ")", Couleurs.CYAN));
    }

    @Override
    public boolean estConsommable() { return false; } // reste équipé, ne disparaît pas
}
