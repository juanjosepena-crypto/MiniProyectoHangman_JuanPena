package co.edu.univalle.poe.mvc.model;

import java.util.List;

public class Partida {
    private String nombreJugador;
    private String palabraSecreta;

    private char[] letrasAdivinadas = new char[6];

    private List<String> letrasProbadas;

    private int intentosRestantes = 6;
    private int erroresCometidos = 0;

    private boolean partidaActiva;
    private boolean resultadoGuardado;

    boolean validarNombre(String nombre) {
        if  (nombre.length() < 3) {
            return false;
        }
            
        return true;
    }

    void iniciarNuevaPartida(String nombre, String palabra){
        this.nombreJugador = nombre;
        this.palabraSecreta = palabra;
    }

}
