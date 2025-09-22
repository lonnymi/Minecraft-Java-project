package utilitaires;

import java.util.Random;

public class AleaUtils {
    private static final Random RNG = new Random();

    public static int entre(int min, int max) {
        return RNG.nextInt(max - min + 1) + min;
    }
}