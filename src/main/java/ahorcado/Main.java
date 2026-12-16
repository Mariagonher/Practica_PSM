package ahorcado;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String modo = "";
        while (!modo.equals("1") && !modo.equals("2")) {
            System.out.println("1) Jugar contra el sistema");
            System.out.println("2) Competición entre dos jugadores");
            System.out.print("Elige modo: ");
            modo = teclado.nextLine().trim();
        }
        if (modo.equals("2")) {
            new Competicion(teclado).jugar();
        } else {
            Juego.jugarPartida(new Partida(new Palabras().elegirAleatoria()), teclado);
        }
    }
}