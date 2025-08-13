package ca.senecacollege.application.hotelsystem;

import ca.senecacollege.application.database.DatabaseInitializer; // New import
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // --- Database Initialization ---
        // This single call handles all table creation and initial data setup.
        DatabaseInitializer.initializeDatabase();

        // --- Application GUI Launch ---
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Welcome.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Hotel Reservation System - KioskInn");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}