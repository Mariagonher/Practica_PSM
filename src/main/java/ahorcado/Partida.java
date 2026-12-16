package ahorcado;

import java.util.HashSet;
import java.util.Set;

public class Partida {
    public static final int MAX_FALLOS = 6;

    private final String palabra;
    private final Set<Character> letrasAcertadas = new HashSet<>();
    private final Set<Character> letrasUsadas = new HashSet<>();
    private int fallos = 0;

    public Partida(String palabra) {
        this.palabra = palabra;
    }

    public boolean yaUsada(char letra) {
        return letrasUsadas.contains(Character.toLowerCase(letra));
    }

    public boolean intentarLetra(char letra) {
        char l = Character.toLowerCase(letra);
        letrasUsadas.add(l);
        if (palabra.indexOf(l) >= 0) {
            letrasAcertadas.add(l);
            return true;
        }
        fallos++;
        return false;
    }

    public String mostrarPalabra() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palabra.length(); i++) {
            char c = palabra.charAt(i);
            sb.append(letrasAcertadas.contains(c) ? c : '_').append(' ');
        }
        return sb.toString().trim();
    }

    public boolean palabraCompleta() {
        for (int i = 0; i < palabra.length(); i++) {
            if (!letrasAcertadas.contains(palabra.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public String getPalabra() {
        return palabra;
    }

    public int getFallos() {
        return fallos;
    }

    public boolean sinIntentos() {
        return fallos >= MAX_FALLOS;
    }
}