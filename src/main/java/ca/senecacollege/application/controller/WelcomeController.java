package ca.senecacollege.application.controller;

import ca.senecacollege.application.hotelsystem.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class WelcomeController {

    @FXML
    private ImageView welcomeImage;
    @FXML
    private Button startBookingButton;
    @FXML
    private Button adminLoginButton;
    @FXML
    private Button feedbackButton;

    @FXML
    public void initialize() {
        try {
            // Load the image from the resources folder
            URL imageUrl = getClass().getResource("/ca/senecacollege/application/images/kiosk_welcome.jpg");
            if (imageUrl != null) {
                Image image = new Image(imageUrl.toExternalForm());
                welcomeImage.setImage(image);
            } else {
                System.err.println("Image file not found. Please place 'kiosk_welcome.jpg' in the correct folder.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleStartBooking(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("/ca/senecacollege/application/hotelsystem/StayDuration.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) startBookingButton.getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("Stay Duration");
        stage.show();
    }

    @FXML
    private void handleAdminLogin(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("/ca/senecacollege/application/hotelsystem/AdminLogin.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) adminLoginButton.getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("Admin Login");
        stage.show();
    }

    @FXML
    private void handleFeedbackButton(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("/ca/senecacollege/application/hotelsystem/FeedbackForm.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) feedbackButton.getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.setTitle("Leave Feedback");
        stage.show();
    }
}