package co.edu.univalle.poe.mvc.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;

import java.util.List;

public class HangmanController {
    @FXML
    private TextField campoNombre;

    @FXML
    private Button botonNuevaPartida;

    @FXML
    private Button botonVerHistorial;

    @FXML
    private HBox contenedorCasillas;

    @FXML
    private List<Label> casillasLetras;

    @FXML
    private Label etiquetaIntentos;

    @FXML
    private Label etiquetaMensaje;
}
