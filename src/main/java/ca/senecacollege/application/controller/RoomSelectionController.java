package ca.senecacollege.application.controller;

import ca.senecacollege.application.dao.RoomDAO;
import ca.senecacollege.application.model.Room;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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
import java.time.LocalDate;
import java.util.List;

public class RoomSelectionController {

    @FXML
    private TableView<Room> roomTable;
    @FXML
    private TableColumn<Room, String> roomNumberColumn;
    @FXML
    private TableColumn<Room, String> roomTypeColumn;
    @FXML
    private TableColumn<Room, Double> priceColumn;
    @FXML
    private TableColumn<Room, Boolean> availabilityColumn;
    @FXML
    private Button nextButton;
    @FXML
    private Button backButton;
    @FXML
    private Button rulesButton; // NEW: The FXML is looking for this now

    private int numberOfGuests;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private RoomDAO roomDAO = new RoomDAO();

    public void setBookingDetails(int numberOfGuests, LocalDate checkInDate, LocalDate checkOutDate) {
        this.numberOfGuests = numberOfGuests;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        System.out.printf("Guests: %d, Check-In: %s, Check-Out: %s%n", numberOfGuests, checkInDate, checkOutDate);
        loadAvailableRooms();
    }

    @FXML
    public void initialize() {
        roomNumberColumn.setCellValueFactory(new PropertyValueFactory<>("roomNumber"));
        roomTypeColumn.setCellValueFactory(new PropertyValueFactory<>("roomType"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("pricePerNight"));
        availabilityColumn.setCellValueFactory(new PropertyValueFactory<>("isAvailable"));
    }

    private void loadAvailableRooms() {
        try {
            // This is where the logic for suggesting rooms will be handled by the DAO
            List<Room> rooms = roomDAO.getAvailableRooms(numberOfGuests);
            ObservableList<Room> observableRooms = FXCollections.observableArrayList(rooms);
            roomTable.setItems(observableRooms);
        } catch (SQLException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Database Error");
            alert.setHeaderText("Failed to Load Rooms");
            alert.setContentText("An error occurred while fetching available rooms. Please try again later.");
            alert.showAndWait();
        }
    }

    @FXML
    private void handleNextButtonAction(ActionEvent event) {
        Room selectedRoom = roomTable.getSelectionModel().getSelectedItem();
        if (selectedRoom != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/GuestInfoForm.fxml"));
                Parent root = loader.load();

                GuestInfoController guestInfoController = loader.getController();
                guestInfoController.setBookingDetails(numberOfGuests, checkInDate, checkOutDate, selectedRoom);

                Stage stage = (Stage) nextButton.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("Guest Information");
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("No Room Selected");
            alert.setContentText("Please select a room from the table to proceed.");
            alert.showAndWait();
        }
    }

    @FXML
    private void handleBackButtonAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/StayDuration.fxml"));
            Parent root = loader.load();

            StayDurationController stayDurationController = loader.getController();
            stayDurationController.setNumberOfGuests(numberOfGuests);

            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Stay Duration");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // NEW: Method to handle the "Rules and Regulations" button
    @FXML
    private void handleRulesButtonAction(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Hotel Rules and Regulations");
        alert.setHeaderText("Room Capacity Rules");
        alert.setContentText("Our rooms are subject to the following rules:\n\n" +
                "• A Single room can accommodate a maximum of two people.\n" +
                "• A Double room can accommodate a maximum of four people.\n" +
                "• Deluxe and Penthouse rooms can accommodate a maximum of two people, but are priced higher.\n" +
                "• For more than two adults but less than five, a Double room or two Single rooms will be offered.\n" +
                "• For more than four adults, multiple Double rooms or a combination of Double and Single rooms will be offered.");
        alert.showAndWait();
    }
}