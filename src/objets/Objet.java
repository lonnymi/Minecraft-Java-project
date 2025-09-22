package objets;

import personnages.Personnage;
import personnages.Heros;

public interface Objet {
    String getNom();
    void appliquer(Heros soi, Personnage cible);
    default boolean estConsommable() { return true; }
}
