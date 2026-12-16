package ahorcado;

import java.util.Scanner;

public class Juego {
    public static boolean jugarPartida(Partida partida, Scanner teclado) {
        while (!partida.palabraCompleta() && !partida.sinIntentos()) {
            System.out.println(Dibujo.dibujar(partida.getFallos()));
            System.out.println(partida.mostrarPalabra());
            System.out.println("Fallos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS);
            System.out.print("Introduce una letra: ");
            String entrada = teclado.nextLine().trim();
            if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Escribe una sola letra.");
                continue;
            }
            char letra = entrada.charAt(0);
            if (partida.yaUsada(letra)) {
                System.out.println("Ya has probado esa letra. No pierdes ningún intento.");
                continue;
            }
            if (partida.intentarLetra(letra)) {
                System.out.println("¡Acierto!");
            } else {
                System.out.println("Esa letra no está.");
            }
        }

        System.out.println(Dibujo.dibujar(partida.getFallos()));
        if (partida.palabraCompleta()) {
            System.out.println(partida.mostrarPalabra());
            System.out.println("¡Victoria! Has adivinado la palabra.");
            return true;
        }
        System.out.println("¡Derrota! Has agotado los " + Partida.MAX_FALLOS + " intentos.");
        System.out.println("La palabra era: " + partida.getPalabra());
        return false;
    }
}