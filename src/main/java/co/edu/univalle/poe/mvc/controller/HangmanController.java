package co.edu.univalle.poe.mvc.controller;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;

public class HangmanController {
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

        // 3. Nombre válido (en el paso 3 aquí crearemos la partida)
        etiquetaMensaje.setText("Nombre validado: " + nombre);
        panelRaiz.requestFocus();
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