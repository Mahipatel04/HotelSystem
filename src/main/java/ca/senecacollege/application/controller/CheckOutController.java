package ca.senecacollege.application.controller;

import ca.senecacollege.application.dao.GuestDAO;
import ca.senecacollege.application.dao.RoomDAO;
import ca.senecacollege.application.hotelsystem.Main;
import ca.senecacollege.application.model.Guest;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class CheckOutController {

    @FXML
    private TextField phoneNumberField;
    @FXML
    private Button searchButton;
    @FXML
    private VBox guestDetailsBox;
    @FXML
    private Label nameLabel;
    @FXML
    private Label roomLabel;
    @FXML
    private Label statusLabel;
    @FXML
    private Label errorLabel;
    @FXML
    private Button confirmCheckOutButton;
    @FXML
    private Button backButton;

    private GuestDAO guestDAO = new GuestDAO();
    private RoomDAO roomDAO = new RoomDAO();
    private Guest currentGuest = null;

    // ADDED METHOD: to receive the guest from the AdminDashboardController
    public void setGuest(Guest guest) {
        this.currentGuest = guest;
        phoneNumberField.setText(guest.getPhoneNumber()); // Prefill the field
        handleSearchButtonAction(new ActionEvent()); // Trigger search to display details
    }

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
                confirmCheckOutButton.setDisable("Checked-out".equals(currentGuest.getStatus()));
                errorLabel.setText("");
            } else {
                guestDetailsBox.setVisible(false);
                confirmCheckOutButton.setDisable(true);
                errorLabel.setText("No guest found with that phone number.");
            }
        } catch (SQLException e) {
            errorLabel.setText("Error searching for guest. Please try again.");
            e.printStackTrace();
        }
    }

    @FXML
    private void handleConfirmCheckOutButtonAction(ActionEvent event) {
        if (currentGuest == null || "Checked-out".equals(currentGuest.getStatus())) {
            errorLabel.setText("This guest is not eligible for checkout.");
            return;
        }

        Alert confirmation = new Alert(AlertType.CONFIRMATION);
        confirmation.setTitle("Confirm Check Out");
        confirmation.setHeaderText("Check Out Guest: " + currentGuest.getFullName());
        confirmation.setContentText("Are you sure you want to check out this guest?");

        confirmation.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    // All database and file loading code are in this single try block.
                    guestDAO.updateGuestStatus(currentGuest.getPhoneNumber(), "Checked-out");
                    roomDAO.updateRoomStatus(currentGuest.getRoomNumber(), true);

                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/CheckoutConfirmed.fxml"));
                    Parent root = loader.load();

                    Stage stage = (Stage) confirmCheckOutButton.getScene().getWindow();
                    stage.setScene(new Scene(root));
                    stage.setTitle("Checkout Confirmed");
                    stage.show();

                } catch (SQLException e) {
                    // Handle database-related errors.
                    errorLabel.setText("Error during checkout. Please try again.");
                    e.printStackTrace();
                    Alert errorAlert = new Alert(AlertType.ERROR);
                    errorAlert.setTitle("Database Error");
                    errorAlert.setHeaderText(null);
                    errorAlert.setContentText("Failed to update guest or room status in the database.");
                    errorAlert.showAndWait();
                } catch (IOException e) {
                    // Handle file-loading errors.
                    e.printStackTrace();
                    Alert errorAlert = new Alert(AlertType.ERROR);
                    errorAlert.setTitle("Navigation Error");
                    errorAlert.setHeaderText(null);
                    errorAlert.setContentText("Failed to load the confirmation page.");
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