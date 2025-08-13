package ca.senecacollege.application.controller;

import ca.senecacollege.application.dao.AdminDAO; // NEW: Import the DAO
import ca.senecacollege.application.hotelsystem.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert; // NEW: Added for error messages
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class AdminLoginController {

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Label errorLabel;
    @FXML
    private Button loginButton;
    @FXML
    private Button cancelButton;

    @FXML
    private void handleLoginButtonAction(ActionEvent event) {
        String username = usernameField.getText();
        String password = passwordField.getText();

        try {
            // NEW: Use the AdminDAO to validate credentials against the database
            boolean isValid = AdminDAO.validateAdminCredentials(username, password);

            if (isValid) {
                // Correct credentials, navigate to admin dashboard
                FXMLLoader loader = new FXMLLoader(Main.class.getResource("AdminDashboard.fxml"));
                Parent root = loader.load();

                Stage stage = (Stage) loginButton.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("Admin Dashboard");
                stage.show();
            } else {
                // Incorrect credentials, show error message
                errorLabel.setText("Incorrect username or password.");
            }
        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("Failed to load admin dashboard.");
        }
    }

    @FXML
    private void handleCancelButtonAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("Welcome.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) cancelButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Hotel Reservation System - KioskInn");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}