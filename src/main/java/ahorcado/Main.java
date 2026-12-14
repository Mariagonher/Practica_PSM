package ahorcado;

public class Main {
    public static void main(String[] args) {
        Palabras catalogo = new Palabras();
        Partida partida = new Partida(catalogo.elegirAleatoria());
        System.out.println(partida.mostrarPalabra());
    }
}