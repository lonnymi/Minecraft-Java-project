package objets;

import personnages.Personnage;
import personnages.Heros;
import utilitaires.Couleurs;

public class Consommable implements Objet {
    public enum Type { SOIN, DEGATS }

    private final String nom;
    private final Type type;
    private final int puissance;

    public Consommable(String nom, Type type, int puissance) {
        this.nom = nom;
        this.type = type;
        this.puissance = puissance;
    }

    @Override
    public String getNom() { return nom; }

    @Override
    public void appliquer(Heros soi, Personnage cible) {
        switch (type) {
            case SOIN -> soi.soigner(puissance);
            case DEGATS -> {
                if (cible != null) {
                    System.out.println(Couleurs.colorer(soi.getNom() + " utilise " + nom + " sur " + cible.getNom(), Couleurs.JAUNE));
                    cible.subirDegats(puissance);
                } else {
                    System.out.println(Couleurs.colorer("Aucun ennemi ciblé.", Couleurs.JAUNE));
                }
            }
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Consommable c)) return false;
        return nom.equals(c.nom);
    }

    @Override
    public int hashCode() { return nom.hashCode(); }

    @Override
    public boolean estConsommable() { return true; }

}