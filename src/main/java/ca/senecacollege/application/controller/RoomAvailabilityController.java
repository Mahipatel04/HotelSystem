package ca.senecacollege.application.controller;

import ca.senecacollege.application.dao.RoomDAO;
import ca.senecacollege.application.model.Room;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class RoomAvailabilityController {

    @FXML
    private TableView<Room> roomTable;
    @FXML
    private TableColumn<Room, String> roomNumberColumn;
    @FXML
    private TableColumn<Room, String> roomTypeColumn;
    @FXML
    private TableColumn<Room, Integer> capacityColumn;
    @FXML
    private TableColumn<Room, Double> priceColumn;
    @FXML
    private TableColumn<Room, String> availabilityColumn;
    @FXML
    private Button backButton;

    private RoomDAO roomDAO = new RoomDAO();

    @FXML
    public void initialize() {
        // Set up the table columns to link to the Room model properties
        roomNumberColumn.setCellValueFactory(new PropertyValueFactory<>("roomNumber"));
        roomTypeColumn.setCellValueFactory(new PropertyValueFactory<>("roomType"));
        capacityColumn.setCellValueFactory(new PropertyValueFactory<>("capacity"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("pricePerNight"));

        // This column will display "Available" or "Occupied" based on the boolean property
        availabilityColumn.setCellValueFactory(cellData -> {
            boolean isAvailable = cellData.getValue().getIsAvailable();
            return new javafx.beans.property.SimpleStringProperty(isAvailable ? "Available" : "Occupied");
        });

        // Load room data from the database
        loadRoomData();
    }

    private void loadRoomData() {
        try {
            roomTable.setItems(roomDAO.getAllRooms());
        } catch (SQLException e) {
            e.printStackTrace();
            Alert errorAlert = new Alert(Alert.AlertType.ERROR);
            errorAlert.setTitle("Database Error");
            errorAlert.setHeaderText("Failed to Load Room Data");
            errorAlert.setContentText("An error occurred while fetching room information from the database.");
            errorAlert.showAndWait();
        }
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