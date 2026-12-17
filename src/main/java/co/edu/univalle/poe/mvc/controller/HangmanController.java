package co.edu.univalle.poe.mvc.controller;
import co.edu.univalle.poe.mvc.model.GestorArchivos;
import co.edu.univalle.poe.mvc.model.Partida;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;

import java.io.IOException;
import java.util.ArrayList;

public class HangmanController {

    private Partida partida; // null = no hay partida
    private GestorArchivos gestorArchivos = new GestorArchivos();
    private ArrayList<Label> casillasLetras = new ArrayList<>();

    @FXML
    private AnchorPane panelRaiz;
    @FXML
    private TextField campoNombre;
    @FXML
    private HBox contenedorCasillas;
    @FXML
    private Label etiquetaEstado;
    @FXML
    private Label etiquetaIntentos;
    @FXML
    private Label etiquetaMensaje;
    @FXML
    private Button botonVerHistorial;
    @FXML
    private Button botonNuevaPartida;

//    @FXML
//    public void initialize() { //Testeando funcionalidad en Vista
//        etiquetaMensaje.setText("Controlador conectado"); // prueba: se borra en el paso 2
//    }

    @FXML
    private void alPulsarNuevaPartida() {
        // 1. Capturando el nombre
        String nombre = campoNombre.getText().trim();

        // 2. Insto al jugador a poner su nombre adecuadamente
        if (nombre.isEmpty()) {
            etiquetaMensaje.setText("Escribe el nombre del jugador.");
            return;
        }
        if (nombre.contains(",")) { //Importante ya que haremos Parsing con comas
            etiquetaMensaje.setText("El nombre no puede tener comas.");
            return;
        }

        // 3. Enviando al modelo palabra de palabras.txt
        String palabra;
        try {
            palabra = gestorArchivos.cargarPalabraAleatoria();
        } catch (IOException e) { //Exception handler
            partida = null;
            contenedorCasillas.getChildren().clear();
            etiquetaIntentos.setText("-");
            etiquetaEstado.setText("No se pudo iniciar la partida");
            etiquetaMensaje.setText(e.getMessage());
            return; //Nada, en caso de haber excepción
        }

        // 4. Enviar al modelo
        partida = new Partida(nombre, palabra);

        // 5. Actualizar la vista
        crearCasillas(palabra.length());
        actualizarCasillas();
        etiquetaIntentos.setText(partida.obtenerIntentosRestantes() + " de " + partida.obtenerMaximoErrores());
        etiquetaEstado.setText("Pulsa una letra del teclado");
        etiquetaMensaje.setText("");
        panelRaiz.requestFocus();
    }

    private void crearCasillas(int cantidad) { //Usa alPulsarNuevaPartida, con estilo
        contenedorCasillas.getChildren().clear();
        casillasLetras.clear();
        for (int i = 0; i < cantidad; i++) {
            Label casilla = new Label("");
            casilla.setMinSize(35, 35);
            casilla.setAlignment(Pos.CENTER);
            casilla.setStyle("-fx-border-color: gray; -fx-background-color: white;"+"-fx-font-size: 16px; -fx-font-weight: bold;");
            casillasLetras.add(casilla);
            contenedorCasillas.getChildren().add(casilla);
        }
    }

    private void actualizarCasillas() {
        char[] letras = partida.obtenerPalabraOculta();
        for (int i = 0; i < letras.length; i++) {
            if (letras[i] == '_') {
            casillasLetras.get(i).setText("");
            }
            else {
                casillasLetras.get(i).setText(String.valueOf(letras[i]).toUpperCase());
            }
        }
    }

    @FXML
    private void alPresionarTecla(KeyEvent evento) {
        if (partida == null || partida.estaTerminada()) {
            return;
        } //Para qué retornaría si no está en partida?

        if (campoNombre.isFocused()) {
            return;
        }// Evita que al poner el nombre se registre tambien como tecla presionada

        // 1.1 . Capturar
        String texto = evento.getCharacter().toLowerCase();

        // 1.2 ¿Es una letra?
        if (texto.length() != 1 || !esLetraValida(texto.charAt(0))) {
            etiquetaMensaje.setText("Dato inválido: escribe una letra de la A a la Z. No pierdes intentos.");
            return;
        }

        char letra = texto.charAt(0);
        String letraMayuscula = String.valueOf(letra).toUpperCase();

        // 3. ¿Ya se probó?
        if (partida.yaSeProbo(letra)) {
            etiquetaMensaje.setText("Ya probaste la letra " + letraMayuscula + ". No pierdes intentos.");
            return;
        }

        // 2. Enviar al modelo
        int veces = partida.probarLetra(letra);

        // 3. Actualizar la vista
        actualizarCasillas();
        etiquetaIntentos.setText(partida.obtenerIntentosRestantes() + " de " + partida.obtenerMaximoErrores());

        if (veces > 0) {
            etiquetaMensaje.setText("La letra " + letraMayuscula + " aparece " + veces + " vez/veces.");
        } else {
            etiquetaMensaje.setText("La letra " + letraMayuscula + " no está en la palabra.");
        }

        // 4. ¿Esta jugada terminó la partida?
        if (partida.estaTerminada()) {
            finalizarPartida();
        }
    }

    private void finalizarPartida() { //Autoexplicado
        String resultado;
        if (partida.estaGanada()) {
            resultado = "Victoria";
        } else {
            resultado = "Derrota";
        }
        String palabra = partida.obtenerPalabraSecreta();
        for (int i = 0; i < palabra.length(); i++) {
            casillasLetras.get(i).setText(String.valueOf(palabra.charAt(i)).toUpperCase());
        }
        etiquetaEstado.setText(resultado);
        String mensaje = "La palabra secreta era: " + palabra.toUpperCase();

        etiquetaMensaje.setText(mensaje); //Ahora, al manejar archivos, debemos manejar excepciones con try-catch
        try {
            gestorArchivos.guardarRegistro(partida.obtenerNombreJugador(), palabra, resultado, partida.obtenerErrores());
        } catch (IOException e) {
            etiquetaMensaje.setText(mensaje + " | Error al guardar el historial: " + e.getMessage());
        }
    }

    private boolean esLetraValida(char c) { //Limita las letras que pueden entrar desde a hasta la z, incluyendo ñ
        return (c >= 'a' && c <= 'z') || c == 'ñ';
    }

    @FXML
    private void alPulsarVerHistorial() {
        String texto;
        if (!gestorArchivos.existeHistorial()) {
            texto = "No hay partidas guardadas.";
        } else {
            try {
                ArrayList<String> registros = gestorArchivos.leerHistorial();
                if (registros.isEmpty()) {
                    texto = "No hay partidas guardadas.";
                } else {
                    texto = "Nombre, Palabra, Resultado, Errores\n\n";
                    for (String registro : registros) {
                        texto = texto + registro + "\n";
                    }
                }
            } catch (IOException e) {
                texto = "No se pudo leer el historial: " + e.getMessage();
            }
        }

        Alert ventana = new Alert(Alert.AlertType.INFORMATION);
        ventana.setTitle("Historial");
        ventana.setHeaderText("Partidas jugadas");
        ventana.setContentText(texto);
        ventana.showAndWait();
        panelRaiz.requestFocus();
    }
}