package ahorcado;

public class Partida {
    private final String palabra;

    public Partida(String palabra) {
        this.palabra = palabra;
    }

    public String mostrarPalabra() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palabra.length(); i++) {
            sb.append("_ ");
        }
        return sb.toString().trim();
    }
}