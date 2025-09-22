package utilitaires;

import java.util.Scanner;

public class Entree {
    private static final Scanner scanner = new Scanner(System.in);

    public static int lireEntier(String invite, int min, int max) {
        while (true) {
            try {
                System.out.print(invite + " ");
                int v = Integer.parseInt(scanner.nextLine().trim());
                if (v < min || v > max) {
                    System.out.println(Couleurs.colorer("Veuillez saisir un nombre entre " + min + " et " + max + ".", Couleurs.JAUNE));
                } else {
                    return v;
                }
            } catch (NumberFormatException e) {
                System.out.println(Couleurs.colorer("Entrée invalide, recommencez.", Couleurs.JAUNE));
            }
        }
    }

    public static String lireLigne(String invite) {
        System.out.print(invite + " ");
        return scanner.nextLine();
    }
}