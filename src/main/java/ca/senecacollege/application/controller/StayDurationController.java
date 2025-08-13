package ca.senecacollege.application.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class StayDurationController {

    @FXML
    private DatePicker checkInDate;

    @FXML
    private DatePicker checkOutDate;

    @FXML
    private Button selectRoomButton;

    @FXML
    private Button backButton;

    private int numberOfGuests;

    public void setNumberOfGuests(int numberOfGuests) {
        this.numberOfGuests = numberOfGuests;
    }

    @FXML
    private void handleSelectRoomButtonAction(ActionEvent event) {
        try {
            LocalDate checkIn = checkInDate.getValue();
            LocalDate checkOut = checkOutDate.getValue();

            // Basic validation
            if (checkIn == null || checkOut == null) {
                showAlert("Please select both check-in and check-out dates.", Alert.AlertType.ERROR);
                return;
            }
            if (checkIn.isAfter(checkOut)) {
                showAlert("Check-out date cannot be before check-in date.", Alert.AlertType.ERROR);
                return;
            }
            if (checkIn.isBefore(LocalDate.now())) {
                showAlert("Check-in date cannot be in the past.", Alert.AlertType.ERROR);
                return;
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/RoomSelection.fxml"));
            Parent root = loader.load();

            RoomSelectionController roomSelectionController = loader.getController();
            roomSelectionController.setBookingDetails(numberOfGuests, checkIn, checkOut);

            Stage stage = (Stage) selectRoomButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Room Selection");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleBackButtonAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/GuestCount.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Number of Guests");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Helper method to show an alert box.
     */
    private void showAlert(String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle("Input Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}