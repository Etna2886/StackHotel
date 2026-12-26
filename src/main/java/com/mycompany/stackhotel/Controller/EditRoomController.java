/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.stackhotel.controller;

import com.mycompany.stackhotel.App;
import com.mycompany.stackhotel.model.Room;
import com.mycompany.stackhotel.model.RoomType;
import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.ComboBoxTableCell;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldListCell;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.util.converter.FloatStringConverter;
import javafx.util.converter.IntegerStringConverter;

/**
 * FXML Controller class
 *
 * @author asola
 */
public class EditRoomController implements Initializable {

    @FXML
    private TableView<Room> tvRoom;
    @FXML
    private TableColumn<Room, Integer> tcBeds;
    @FXML
    private TableColumn<Room, RoomType> tcType;
    @FXML
    private TableColumn<Room, Float> tcPrice;
    @FXML
    private Menu admin;

    // public static Admin logedAdmin;
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        //falta llamar a la bd
        //admin.setText(logedAdmin.getName);
        ObservableList rooms = FXCollections.observableArrayList();
        tcBeds.setCellValueFactory(new PropertyValueFactory("Beds"));
        tcType.setCellValueFactory(new PropertyValueFactory("Type"));
        tcPrice.setCellValueFactory(new PropertyValueFactory("Price"));
        tvRoom.setItems(rooms);
        editData();

    }

    private void editData() {
        tcBeds.setCellFactory(TextFieldTableCell.forTableColumn(new IntegerStringConverter()));
        tcBeds.setOnEditCommit((TableColumn.CellEditEvent<Room, Integer> t) -> {
            //guardar en la db
        });
        tcType.setCellFactory(ComboBoxTableCell.forTableColumn(RoomType.values()));
        tcType.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Room, RoomType>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Room, RoomType> t) {
                //guardar en la db
            }
        });
        tcPrice.setCellFactory(TextFieldTableCell.forTableColumn(new FloatStringConverter()));
        tcPrice.setOnEditCommit(new EventHandler<TableColumn.CellEditEvent<Room, Float>>() {
            @Override
            public void handle(TableColumn.CellEditEvent<Room, Float> t) {
                //guardar en la db
            }
        });
    }

    @FXML
    private void goToExtraServices() throws IOException {
        //App.setRoot("EditExtraServices");
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("SingnIn Error");
        alert.setContentText("Invalid name.");
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            admin.setText("ok");
        } else {
            admin.setText("ko");
        }
    }

    @FXML
    private void logOut() {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("s");
        alerta.setContentText("sdf");
        alerta.showAndWait();
        //logedAdmin = null;
        //App.setRoot("MainView");
    }
}
