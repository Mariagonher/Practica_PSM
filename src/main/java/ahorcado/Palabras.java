package ahorcado;

import java.util.Random;

public class Palabras {
    private static final String[] CATALOGO = {
        "java", "ordenador", "programa", "teclado", "pantalla",
        "variable", "compilador", "metodo", "clase", "objeto"
    };

    private final Random azar = new Random();

    public String elegirAleatoria() {
        return CATALOGO[azar.nextInt(CATALOGO.length)];
    }
}