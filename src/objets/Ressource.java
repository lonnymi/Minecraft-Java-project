package objets;

import personnages.Heros;
import personnages.Personnage;
import utilitaires.Couleurs;

public class Ressource implements Objet {
    private final String nom;

    public Ressource(String nom) { this.nom = nom; }

    @Override public String getNom() { return nom; }

    @Override
    public void appliquer(Heros soi, Personnage cible) {
        System.out.println(Couleurs.colorer(
                "Ce minerai ne s'utilise pas directement.",
                Couleurs.JAUNE
        ));
    }

    @Override public boolean estConsommable() { return false; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if(!(o instanceof Ressource r)) return false;
        return nom.equals(r.nom);
    }
    @Override public int hashCode() { return nom.hashCode(); }
}
