package co.edu.univalle.poe.mvc.model;

import java.io.*;
import java.util.ArrayList;
import java.util.Random;

public class GestorArchivos {

    private String rutaPalabras = "palabras.txt";
    private String rutaHistorial = "historial.txt";

    public String cargarPalabraAleatoria() throws IOException {
        File archivo = new File(rutaPalabras);

        if (!archivo.exists()) {
            throw new IOException("No se encontró el archivo palabras.txt");
        }

        ArrayList<String> palabras = new ArrayList<>();
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                linea = linea.trim();
                if (!linea.isEmpty()) {
                    palabras.add(linea.toLowerCase());
                }
            }
        }

        if (palabras.isEmpty()) {
            throw new IOException("El archivo palabras.txt está vacío");
        }

        Random azar = new Random();
        int posicion = azar.nextInt(palabras.size()); // azar.nextInt(palabras.size()) permite elegir entero entre 0 y el size de palabras -1.
        return palabras.get(posicion);
    }

    public void guardarRegistro(String nombre, String palabra, String resultado, int errores) throws // Como había mencionado antes, hacemos uso de las comas para separar las características de las partidas registradas
            IOException {
        try (FileWriter escritor = new FileWriter(rutaHistorial, true)) {
            String linea = nombre + "," + palabra + "," + resultado + "," + errores;
            escritor.write(linea + System.lineSeparator());
        }
    }

    public ArrayList<String> leerHistorial() throws IOException {
        ArrayList<String> registros = new ArrayList<>();
        try (BufferedReader lector = new BufferedReader(new FileReader(rutaHistorial))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    registros.add(linea);
                }
            }
        }
        return registros;
    }

    public boolean existeHistorial() {
        return new File(rutaHistorial).exists();
    }
}
