package ca.senecacollege.application.controller;

import ca.senecacollege.application.dao.GuestDAO;
import ca.senecacollege.application.dao.RoomDAO;
import ca.senecacollege.application.model.Guest;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class CancelReservationController {

    @FXML private TextField phoneNumberField;
    @FXML private VBox guestDetailsBox;
    @FXML private Label nameLabel;
    @FXML private Label roomLabel;
    @FXML private Label statusLabel;
    @FXML private Label errorLabel;
    @FXML private Button confirmCancelButton;
    @FXML private Button backButton;

    private GuestDAO guestDAO = new GuestDAO();
    private RoomDAO roomDAO = new RoomDAO();
    private Guest currentGuest = null;

    @FXML
    public void initialize() {
        guestDetailsBox.setVisible(false);
        errorLabel.setText("");
    }

    @FXML
    private void handleSearchButtonAction(ActionEvent event) {
        String phoneNumber = phoneNumberField.getText();
        if (phoneNumber.isEmpty()) {
            errorLabel.setText("Please enter a phone number.");
            return;
        }

        try {
            currentGuest = guestDAO.findGuestByPhoneNumber(phoneNumber);
            if (currentGuest != null) {
                nameLabel.setText("Guest Name: " + currentGuest.getFullName());
                roomLabel.setText("Room Number: " + currentGuest.getRoomNumber());
                statusLabel.setText("Status: " + currentGuest.getStatus());

                guestDetailsBox.setVisible(true);
                // Disable button if guest is not checked in
                confirmCancelButton.setDisable(!"Checked-in".equals(currentGuest.getStatus()));
                errorLabel.setText("");
            } else {
                guestDetailsBox.setVisible(false);
                confirmCancelButton.setDisable(true);
                errorLabel.setText("No guest found with that phone number.");
            }
        } catch (SQLException e) {
            errorLabel.setText("Error searching for guest. Please try again.");
            e.printStackTrace();
        }
    }

    @FXML
    private void handleConfirmCancelButtonAction(ActionEvent event) {
        if (currentGuest == null || !"Checked-in".equals(currentGuest.getStatus())) {
            errorLabel.setText("This guest's reservation cannot be cancelled.");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirm Cancellation");
        confirmation.setHeaderText("Cancel Reservation for: " + currentGuest.getFullName());
        confirmation.setContentText("Are you sure you want to cancel this reservation? This action cannot be undone.");

        confirmation.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    // Update guest status to "Cancelled"
                    guestDAO.updateGuestStatus(currentGuest.getPhoneNumber(), "Cancelled");
                    // Update room status to available (true)
                    roomDAO.updateRoomStatus(currentGuest.getRoomNumber(), true);

                    Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                    successAlert.setTitle("Success");
                    successAlert.setHeaderText("Reservation Cancelled");
                    successAlert.setContentText("The reservation for " + currentGuest.getFullName() + " has been successfully cancelled.");
                    successAlert.showAndWait();

                    // Navigate back to the admin dashboard
                    handleBackButtonAction(event);

                } catch (SQLException e) {
                    errorLabel.setText("Error during cancellation. Please try again.");
                    e.printStackTrace();
                    Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                    errorAlert.setTitle("Database Error");
                    errorAlert.setHeaderText(null);
                    errorAlert.setContentText("Failed to update guest or room status in the database.");
                    errorAlert.showAndWait();
                }
            }
        });
    }

    @FXML
    private void handleBackButtonAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/AdminDashboard.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Admin Dashboard");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}