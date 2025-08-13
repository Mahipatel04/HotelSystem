package ca.senecacollege.application.controller;

import ca.senecacollege.application.dao.GuestDAO;
import ca.senecacollege.application.model.Guest;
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
import javafx.scene.control.TableRow;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseButton;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class ReportController {

    @FXML
    private TableView<Guest> guestTable;
    @FXML
    private TableColumn<Guest, String> nameColumn;
    @FXML
    private TableColumn<Guest, String> phoneColumn;
    @FXML
    private TableColumn<Guest, String> emailColumn;
    @FXML
    private TableColumn<Guest, String> roomColumn;
    @FXML
    private TableColumn<Guest, String> statusColumn;
    @FXML
    private Button backButton;

    private GuestDAO guestDAO = new GuestDAO();

    @FXML
    public void initialize() {
        // Set up the table columns
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        roomColumn.setCellValueFactory(new PropertyValueFactory<>("roomNumber"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadGuestData();

        // ADDED CODE: Add a listener for double-clicks on table rows
        guestTable.setRowFactory(tv -> {
            TableRow<Guest> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty() && event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
                    Guest clickedGuest = row.getItem();
                    showGuestDetails(clickedGuest);
                }
            });
            return row;
        });
    }

    private void loadGuestData() {
        try {
            // guestDAO.getAllGuests() returns a List<Guest>
            List<Guest> guestsList = guestDAO.getAllGuests();

            // CORRECTED LINE: Convert the List to an ObservableList
            ObservableList<Guest> guests = FXCollections.observableArrayList(guestsList);

            guestTable.setItems(guests);
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to load guest data from the database.");
        }
    }

    private void showGuestDetails(Guest guest) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/GuestDetails.fxml"));
            Parent root = loader.load();

            GuestDetailsController controller = loader.getController();
            controller.setGuest(guest);

            Stage stage = (Stage) guestTable.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Guest Details");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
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

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}