package ca.senecacollege.application.controller;

import ca.senecacollege.application.dao.GuestDAO;
import ca.senecacollege.application.hotelsystem.Main;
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
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class GuestFeedbackController {

    @FXML
    private TextField idField;
    @FXML
    private Button validateButton;
    @FXML
    private Label statusLabel;
    @FXML
    private TextArea feedbackArea;
    @FXML
    private Button submitButton;
    @FXML
    private Button backButton;

    private GuestDAO guestDAO = new GuestDAO();

    @FXML
    public void initialize() {
        feedbackArea.setDisable(true);
        submitButton.setDisable(true);
    }

    @FXML
    private void handleValidateButton(ActionEvent event) {
        String phoneNumber = idField.getText();
        if (phoneNumber.isEmpty()) {
            statusLabel.setText("Please enter your phone number.");
            return;
        }

        try {
            Guest guest = guestDAO.findGuestByPhoneNumber(phoneNumber);

            if (guest != null && "Checked-out".equals(guest.getStatus())) {
                statusLabel.setText("You are eligible to leave feedback.");
                statusLabel.setStyle("-fx-text-fill: green;");
                feedbackArea.setDisable(false);
                submitButton.setDisable(false);
            } else {
                statusLabel.setText("You are not eligible to leave feedback. Please check out first.");
                statusLabel.setStyle("-fx-text-fill: red;");
                feedbackArea.setDisable(true);
                submitButton.setDisable(true);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            statusLabel.setText("An error occurred while checking eligibility.");
            statusLabel.setStyle("-fx-text-fill: red;");
        }
    }

    @FXML
    private void handleSubmitButton(ActionEvent event) {
        String feedbackText = feedbackArea.getText();
        if (feedbackText.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning");
            alert.setHeaderText("Feedback is Empty");
            alert.setContentText("Please write some feedback before submitting.");
            alert.showAndWait();
            return;
        }

        String phoneNumber = idField.getText();
        try {
            guestDAO.saveGuestFeedback(phoneNumber, feedbackText);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText("Feedback Submitted");
            alert.setContentText("Thank you for your feedback!");
            alert.showAndWait();

            handleBackButton(event);

        } catch (SQLException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Failed to Submit Feedback");
            alert.setContentText("An error occurred while saving your feedback. Please try again.");
            alert.showAndWait();
        }
    }

    @FXML
    private void handleBackButton(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/Welcome.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Hotel Reservation System");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}