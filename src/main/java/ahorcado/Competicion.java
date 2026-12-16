package ahorcado;

import java.util.Scanner;

public class Competicion {
    public static final int PARTIDAS = 5;
    public static final int VICTORIAS_NECESARIAS = PARTIDAS / 2 + 1;

    private final Scanner teclado;
    private final String[] jugadores = {"Jugador 1", "Jugador 2"};

    public Competicion(Scanner teclado) {
        this.teclado = teclado;
    }

    public void jugar() {
        int[] victorias = new int[2];
        int ronda = 1;
        while (victorias[0] < VICTORIAS_NECESARIAS && victorias[1] < VICTORIAS_NECESARIAS) {
            int proponente = (ronda - 1) % 2;
            int adivinador = 1 - proponente;
            System.out.println("=== Partida " + ronda + " de " + PARTIDAS + " ===");
            System.out.println(jugadores[proponente] + " propone la palabra y "
                    + jugadores[adivinador] + " la adivina.");
            String palabra = pedirPalabra(jugadores[proponente]);
            ocultarPantalla();
            boolean acierta = Juego.jugarPartida(new Partida(palabra), teclado);
            int ganadorRonda = acierta ? adivinador : proponente;
            victorias[ganadorRonda]++;
            System.out.println("Punto para " + jugadores[ganadorRonda] + ".");
            mostrarMarcador(victorias);
            ronda++;
        }
        int campeon = victorias[0] > victorias[1] ? 0 : 1;
        System.out.println("¡" + jugadores[campeon] + " gana la competición!");
    }

    private void mostrarMarcador(int[] victorias) {
        System.out.println("Marcador: " + jugadores[0] + " " + victorias[0]
                + " - " + victorias[1] + " " + jugadores[1]);
    }

    private String pedirPalabra(String nombre) {
        while (true) {
            System.out.print(nombre + ", escribe la palabra secreta (que no mire el otro jugador): ");
            String palabra = teclado.nextLine().trim().toLowerCase();
            if (palabra.length() >= 2 && palabra.chars().allMatch(Character::isLetter)) {
                return palabra;
            }
            System.out.println("La palabra debe tener al menos 2 letras y solo letras.");
        }
    }

    private void ocultarPantalla() {
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }
}