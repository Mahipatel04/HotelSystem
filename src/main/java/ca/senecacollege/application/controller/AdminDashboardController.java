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
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class AdminDashboardController {

    @FXML
    private TextField searchField;
    @FXML
    private Button searchButton;
    @FXML
    private TableView<Guest> guestTable;
    @FXML
    private TableColumn<Guest, String> nameColumn;
    @FXML
    private TableColumn<Guest, String> phoneColumn;
    @FXML
    private TableColumn<Guest, String> roomColumn;
    @FXML
    private TableColumn<Guest, String> statusColumn;
    @FXML
    private Button checkOutButton;
    @FXML
    private Button discountButton;
    @FXML
    private Button cancelReservationButton;
    @FXML
    private Button viewRoomsButton;
    @FXML
    private Button generateReportButton;
    @FXML
    private Button logoutButton;

    private GuestDAO guestDAO = new GuestDAO();

    @FXML
    public void initialize() {
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        roomColumn.setCellValueFactory(new PropertyValueFactory<>("roomNumber"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadGuestData();
    }

    private void loadGuestData() {
        try {
            // guestDAO.getAllGuests() returns a List<Guest>
            List<Guest> guestsList = guestDAO.getAllGuests();

            // Convert the List to an ObservableList
            ObservableList<Guest> guests = FXCollections.observableArrayList(guestsList);

            guestTable.setItems(guests);
        } catch (SQLException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Database Error");
            alert.setHeaderText("Could not load guest data.");
            alert.setContentText("Please check your database connection and try again.");
            alert.showAndWait();
        }
    }

    @FXML
    private void handleSearchButtonAction(ActionEvent event) {
        String query = searchField.getText();
        loadGuestData();
    }

    @FXML
    private void handleCheckOutButtonAction(ActionEvent event) {
        Guest selectedGuest = guestTable.getSelectionModel().getSelectedItem();
        if (selectedGuest != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/CheckOutPage.fxml"));
                Parent root = loader.load();

                CheckOutController controller = loader.getController();
                controller.setGuest(selectedGuest);

                Stage stage = (Stage) checkOutButton.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("Check Out Guest");
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Guest Selected");
            alert.setHeaderText(null);
            alert.setContentText("Please select a guest from the table to check out.");
            alert.showAndWait();
        }
    }

    @FXML
    private void handleDiscountButtonAction(ActionEvent event) {
        Guest selectedGuest = guestTable.getSelectionModel().getSelectedItem();
        if (selectedGuest != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/DiscountPage.fxml"));
                Parent root = loader.load();

                DiscountController controller = loader.getController();
                controller.setGuest(selectedGuest);

                Stage stage = (Stage) discountButton.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("Apply Discount");
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Guest Selected");
            alert.setHeaderText(null);
            alert.setContentText("Please select a guest from the table to apply a discount.");
            alert.showAndWait();
        }
    }

    @FXML
    private void handleCancelReservationButtonAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/CancelReservationPage.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) cancelReservationButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Cancel Guest Reservation");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleViewRoomsButtonAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/RoomAvailability.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) viewRoomsButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Room Availability");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @FXML
    private void handleGenerateReportButtonAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/ReportPage.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) generateReportButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Guest Report");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleLogoutButtonAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/Welcome.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) logoutButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Login");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}