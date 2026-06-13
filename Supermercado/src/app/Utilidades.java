package app;

import java.util.Random;

public class Utilidades {

    // Simula una limpieza de pantalla imprimiendo saltos de línea
    public static void limpiarConsola() {
        for (int i = 0; i < 5; i++) {
            System.out.println();
        }
    }

    // Usa la clase Random para generar un código/ID aleatorio de 4 dígitos si se necesita
    public static int generarIdAleatorio() {
        Random random = new Random();
        return random.nextInt(9000) + 1000; // Genera números entre 1000 y 9999
    }

    // Ejemplo de uso de Math.max usando lógica equivalente o la librería
    public static int obtenerMayorStock(int stockActual, int nuevoStock) {
        return Math.max(stockActual, nuevoStock);
    }
}