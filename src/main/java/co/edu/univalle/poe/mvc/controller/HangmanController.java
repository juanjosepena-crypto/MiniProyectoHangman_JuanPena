package co.edu.univalle.poe.mvc.controller;
import co.edu.univalle.poe.mvc.model.Partida;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;

import java.util.ArrayList;

public class HangmanController {

    private Partida partida; // null = no hay partida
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

        // 3. Enviando al modelo palabra fija (por ahora)
        String palabra = "palabra";
        partida = new Partida(nombre, palabra);

        // 4. Actualizar la vista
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
        } else {
            casillasLetras.get(i).setText(String.valueOf(letras[i]).toUpperCase());
        }
    }
}

    @FXML
    private void alPulsarVerHistorial() {
        etiquetaMensaje.setText("Pulsaste Ver Historial");
    }
    @FXML
    private void alPresionarTecla(KeyEvent evento) {
        etiquetaMensaje.setText("Tecleaste: " + evento.getCharacter());
    }
}