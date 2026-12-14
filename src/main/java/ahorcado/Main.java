package ahorcado;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Palabras catalogo = new Palabras();
        Partida partida = new Partida(catalogo.elegirAleatoria());
        Scanner teclado = new Scanner(System.in);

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
            if (partida.intentarLetra(entrada.charAt(0))) {
                System.out.println("¡Acierto!");
            } else {
                System.out.println("Esa letra no está.");
            }
        }
        System.out.println(Dibujo.dibujar(partida.getFallos()));
        System.out.println(partida.mostrarPalabra());
        if (partida.palabraCompleta()) {
            System.out.println("¡Has adivinado la palabra!");
        }
    }
}