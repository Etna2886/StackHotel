/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.stackhotel.controller;

import com.mycompany.stackhotel.App;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Menu;

/**
 * FXML Controller class
 *
 * @author asola
 */
public class ClientProfileController implements Initializable {

    @FXML
    private Button btnHome;
    @FXML
    private Menu mnUser;
    @FXML
    private Button btnDelete;
    @FXML
    private ListView<String> lvReservation;
    @FXML
    private ListView<String> lvExtraS;
    @FXML
    private Label lblError;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // fata llamar a la bd
        lblError.setVisible(false);
        ArrayList<String> letras = new ArrayList<>(Arrays.asList("A", "B", "c"));
        ObservableList bookedRooms = FXCollections.observableArrayList(letras);
        lvReservation.setItems(bookedRooms);
        lvReservation.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                // fata llamar a la bd
                ArrayList<String> letra = new ArrayList<>(Arrays.asList("9", "2", "c", "s"));
                ObservableList bookedExtraS = FXCollections.observableArrayList(letra);
                lvExtraS.setItems(bookedExtraS);
            } else if (event.getClickCount() == 2) {
                // try {
                // App.setRoot("Book");
                System.out.println("com.mycompany.stackhotel.controller.ClientProfileController.initialize()");
                // } catch (IOException ex) {
                // System.getLogger(ClientProfileController.class.getName()).log(System.Logger.Level.ERROR,
                // (String) null, ex);
                // }
            }
        });

    }

    @FXML
    private void logOut() {
        // logedAdmin = null;
        // App.setRoot("MainView");
    }

    @FXML
    private void delete() {
        // falta: borrar lo selecionado y llamar a la bd para actualizar la lista
        if (lvReservation.getSelectionModel().getSelectedItem() == null && lvExtraS.getSelectionModel().getSelectedItem() == null) {
            lblError.setVisible(true);
        } else {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Warning");
            alert.setContentText("Are yoy sure you want to cancell the booking?");
            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                btnDelete.setText("a");
                if (lvExtraS.getSelectionModel().getSelectedItem() == null) {
                    // borrar la reserva y extra services relacionados y cargar de nuevo las listas
                    ArrayList<String> letras = new ArrayList<>(Arrays.asList("A", "B", "c"));
                    ObservableList bookedRooms = FXCollections.observableArrayList(letras);
                    ObservableList bookedExtraS = FXCollections.observableArrayList(letras);
                    lvExtraS.setItems(bookedExtraS);
                    lvReservation.setItems(bookedRooms);
                }
                if (lvExtraS.getSelectionModel().getSelectedItem() != null) {
                    // borrar el extra service y recargar la lista
                    ObservableList bookedExtraS = FXCollections.observableArrayList();
                    lvExtraS.setItems(bookedExtraS);
                }
                lvReservation.getSelectionModel().clearSelection();
                lvExtraS.getSelectionModel().clearSelection();
            } else {
                btnDelete.setText("C");
            }
            lblError.setVisible(false);
        }
    }

    @FXML
    private void goHome() throws IOException {
        App.setRoot("EditRoom");
    }

}
