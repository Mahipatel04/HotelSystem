package ca.senecacollege.application.controller;

import ca.senecacollege.application.hotelsystem.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class CheckoutConfirmedController {

    @FXML
    private Button mainMenuButton;

    @FXML
    private void handleMainMenuButton(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("Welcome.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) mainMenuButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Hotel Reservation System - KioskInn");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}