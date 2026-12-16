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

    @FXML
    public void initialize() {
        etiquetaMensaje.setText("Controlador conectado"); // prueba: se borra en el paso 2
    }
    @FXML
    private void alPulsarNuevaPartida() {
        etiquetaMensaje.setText("Pulsaste Nueva Partida");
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