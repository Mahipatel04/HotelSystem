package ca.senecacollege.application.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class GuestCountController {

    @FXML
    private Button backButton;

    @FXML
    private Spinner<Integer> guestSpinner;

    @FXML
    public void initialize() {
        SpinnerValueFactory<Integer> valueFactory =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 1);
        guestSpinner.setValueFactory(valueFactory);
    }

    @FXML
    private void handleNextButtonAction(ActionEvent event) {
        int numberOfGuests = guestSpinner.getValue();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/StayDuration.fxml"));
            Parent root = loader.load();

            StayDurationController stayDurationController = loader.getController();
            stayDurationController.setNumberOfGuests(numberOfGuests);

            Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Stay Duration");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleBackButtonAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/Welcome.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Hotel Reservation System - KioskInn");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}