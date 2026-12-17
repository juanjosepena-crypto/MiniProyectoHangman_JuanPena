package co.edu.univalle.poe.mvc.model;

import java.util.List;

public class Partida {
    private String nombreJugador;
    private String palabraSecreta;

    private char[] letrasAdivinadas;
    private List<String> letrasProbadas;

    private final int MAX_ERRORES = 6;
    private int erroresCometidos;

    private boolean partidaActiva;
    private boolean resultadoGuardado;

    public Partida(String nombreJugador, String palabraSecreta) {
        this.nombreJugador = nombreJugador;
        this.palabraSecreta = palabraSecreta;
        this.erroresCometidos = 0;
        this.letrasAdivinadas = new char[palabraSecreta.length()];
        for (int i = 0; i < letrasAdivinadas.length; i++) {
            letrasAdivinadas[i] ='_';
        }
    }

    public char[] obtenerPalabraOculta() {
        return letrasAdivinadas;
    }

    public int obtenerMaximoErrores() {
        return MAX_ERRORES;
    }

    public int obtenerIntentosRestantes() {
        return MAX_ERRORES - erroresCometidos;
    }

    public int obtenerErrores() {
        return erroresCometidos;
    }

    public String obtenerPalabraSecreta() {
        return palabraSecreta;
    }

    public String obtenerNombreJugador() {
        return nombreJugador;
    }

    public int probarLetra(char letra) {
        int veces = 0;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) { // chartAt(i), con i recorriendo la posición de los caracteres de palabraSecreta va verificando uno a uno las letras, dejando constancia, coincidan o no
                letrasAdivinadas[i] = letra;
                veces++;
            }
        }
        return veces;
    }
}
