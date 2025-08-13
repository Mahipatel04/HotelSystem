package ca.senecacollege.application.controller;

import ca.senecacollege.application.model.Room;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class GuestInfoController {

    @FXML
    private TextField fullNameField;
    @FXML
    private TextField phoneField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField addressField;
    @FXML
    private TextField nationalityField;
    @FXML
    private ChoiceBox<String> genderChoice;
    @FXML
    private ComboBox<String> idTypeComboBox;
    @FXML
    private TextField idNumberField;
    @FXML
    private Button goToConfirmationButton;
    @FXML
    private Button backButton;

    private int numberOfGuests;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Room selectedRoom;

    public void setBookingDetails(int numberOfGuests, LocalDate checkInDate, LocalDate checkOutDate, Room selectedRoom) {
        this.numberOfGuests = numberOfGuests;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.selectedRoom = selectedRoom; // THIS LINE WAS MISSING
        System.out.printf("Booking details: Guests=%d, Dates=%s to %s, Room=%s%n",
                numberOfGuests, checkInDate, checkOutDate, selectedRoom.getRoomNumber());
    }

    @FXML
    public void initialize() {
        genderChoice.getItems().addAll("Male", "Female", "Other");
        idTypeComboBox.getItems().addAll("Passport", "Driver's License", "National ID");
    }

    @FXML
    private void handleGoToConfirmationButtonAction(ActionEvent event) {
        // Simple validation to ensure fields are not empty
        if (fullNameField.getText().isEmpty() || phoneField.getText().isEmpty() || emailField.getText().isEmpty() || idNumberField.getText().isEmpty()) {
            showAlert("Please fill in all the required fields.", Alert.AlertType.ERROR);
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/BookingConfirmation.fxml"));
            Parent root = loader.load();

            BookingConfirmationController controller = loader.getController();
            controller.setBookingDetails(numberOfGuests, checkInDate, checkOutDate, selectedRoom,
                    fullNameField.getText(), phoneField.getText(), emailField.getText());

            Stage stage = (Stage) goToConfirmationButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Booking Confirmation");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleBackButtonAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/RoomSelection.fxml"));
            Parent root = loader.load();

            RoomSelectionController roomSelectionController = loader.getController();
            roomSelectionController.setBookingDetails(numberOfGuests, checkInDate, checkOutDate);

            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Room Selection");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String message, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle("Input Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}