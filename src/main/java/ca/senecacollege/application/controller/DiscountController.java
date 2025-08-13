package ca.senecacollege.application.controller;

import ca.senecacollege.application.dao.GuestDAO;
import ca.senecacollege.application.dao.DiscountDAO; // We need to create this
import ca.senecacollege.application.model.Guest;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class DiscountController {

    @FXML
    private TextField phoneNumberField;
    @FXML
    private Button searchButton;
    @FXML
    private VBox discountForm;
    @FXML
    private TextField discountField;
    @FXML
    private TextArea reasonArea;
    @FXML
    private Button applyButton;
    @FXML
    private Button backButton;
    @FXML
    private Label statusLabel;

    private GuestDAO guestDAO = new GuestDAO();
    private DiscountDAO discountDAO = new DiscountDAO();
    private Guest currentGuest = null;

    // ADDED METHOD: to receive the guest from the AdminDashboardController
    public void setGuest(Guest guest) {
        this.currentGuest = guest;
        phoneNumberField.setText(guest.getPhoneNumber()); // Prefill the field
        handleSearchButton(new ActionEvent()); // Trigger search to display details
    }

    @FXML
    public void initialize() {
        discountForm.setVisible(false);
        applyButton.setDisable(true);
    }

    @FXML
    private void handleSearchButton(ActionEvent event) {
        String phoneNumber = phoneNumberField.getText();
        if (phoneNumber.isEmpty()) {
            statusLabel.setText("Please enter a phone number.");
            return;
        }

        try {
            currentGuest = guestDAO.findGuestByPhoneNumber(phoneNumber);
            if (currentGuest != null) {
                statusLabel.setText("Guest found: " + currentGuest.getFullName());
                statusLabel.setStyle("-fx-text-fill: green;");
                discountForm.setVisible(true);
                applyButton.setDisable(false);
            } else {
                statusLabel.setText("No guest found with that phone number.");
                statusLabel.setStyle("-fx-text-fill: red;");
                discountForm.setVisible(false);
                applyButton.setDisable(true);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            statusLabel.setText("Error searching for guest.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    @FXML
    private void handleApplyButton(ActionEvent event) {
        if (currentGuest == null) {
            statusLabel.setText("Please search for a guest first.");
            return;
        }

        try {
            double discountPercentage = Double.parseDouble(discountField.getText());
            String reason = reasonArea.getText();

            // Insert the discount into the database
            discountDAO.insertDiscount(currentGuest.getGuestID(), discountPercentage, reason);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText("Discount Applied");
            alert.setContentText("A " + discountPercentage + "% discount has been applied to " + currentGuest.getFullName() + "'s bill.");
            alert.showAndWait();

            // Clear the form and reset the view
            phoneNumberField.clear();
            discountField.clear();
            reasonArea.clear();
            discountForm.setVisible(false);
            applyButton.setDisable(true);
            statusLabel.setText("");

        } catch (NumberFormatException e) {
            statusLabel.setText("Invalid discount percentage. Please enter a number.");
            statusLabel.setStyle("-fx-text-fill: red;");
        } catch (SQLException e) {
            e.printStackTrace();
            statusLabel.setText("An error occurred while applying the discount.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    @FXML
    private void handleBackButton(ActionEvent event) {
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