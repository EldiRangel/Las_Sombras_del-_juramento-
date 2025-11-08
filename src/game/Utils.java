package game;

import java.util.Random;

public class Utils {
    private static Random random = new Random();

    public static int generarNumero(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    public static void pausa(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void limpiarPantalla() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    public static boolean probabilidad(int porcentaje) {
        return random.nextInt(100) < porcentaje;
    }
}