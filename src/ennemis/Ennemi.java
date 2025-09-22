package ennemis;

import personnages.Personnage;

public abstract class Ennemi extends Personnage {
    public Ennemi(String nom, int pvMax, int attaque, int defense) {
        super(nom, pvMax, attaque, defense);
    }
}