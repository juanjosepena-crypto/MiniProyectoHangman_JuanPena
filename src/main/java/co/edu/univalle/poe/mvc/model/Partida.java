package co.edu.univalle.poe.mvc.model;

import java.util.ArrayList;
import java.util.List;

public class Partida {
    private String nombreJugador;
    private String palabraSecreta;

    private char[] letrasAdivinadas;
    private ArrayList<Character> letrasProbadas;

    private final int MAX_ERRORES = 6;
    private int erroresCometidos;

    private boolean partidaActiva;
    private boolean resultadoGuardado;

    public Partida(String nombreJugador, String palabraSecreta) {
        this.nombreJugador = nombreJugador;
        this.palabraSecreta = palabraSecreta;
        this.erroresCometidos = 0;
        this.letrasProbadas = new ArrayList<>();
        this.letrasAdivinadas = new char[palabraSecreta.length()];
        for (int i = 0; i < letrasAdivinadas.length; i++) {
            letrasAdivinadas[i] ='_';
        }
    }

    public boolean yaSeProbo(char letra) {
        return letrasProbadas.contains(letra);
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

    public int probarLetra(char letra) { //Ya no solo prueba la letra, sino que la registra y actualiza (en caso de no ser una letra indicada) la cantidad de errores
        letrasProbadas.add(letra);
        int veces = 0;
        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) {
                letrasAdivinadas[i] = letra;
                veces++;
            }
        }
        if (veces == 0) {
            erroresCometidos++;
        }
        return veces;
    }

    public boolean estaGanada() { //Agregando estados de partida
        for (int i = 0; i < letrasAdivinadas.length; i++) {
            if (letrasAdivinadas[i] == '_') {
            return false;
            }
        }
        return true;
    }

    public boolean estaPerdida() {
        return erroresCometidos >= MAX_ERRORES;
    }

    public boolean estaTerminada() {
        return estaGanada() || estaPerdida();
    }
}
