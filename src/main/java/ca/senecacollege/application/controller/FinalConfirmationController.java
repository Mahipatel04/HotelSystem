package ca.senecacollege.application.controller;

import ca.senecacollege.application.dao.GuestDAO;
import ca.senecacollege.application.dao.RoomDAO;
import ca.senecacollege.application.dao.ReservationDAO;
import ca.senecacollege.application.hotelsystem.Main;
import ca.senecacollege.application.model.Guest;
import ca.senecacollege.application.model.Room;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;

public class FinalConfirmationController {

    @FXML
    private Text thankYouMessage;
    @FXML
    private Button mainMenuButton;

    private Guest guest;
    private Room room;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    public void setBookingDetails(Guest guest, Room room, LocalDate checkInDate, LocalDate checkOutDate) {
        this.guest = guest;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        String message = "Thank you, " + guest.getFirstName() + " " + guest.getLastName() + ".\nYour booking has been successfully finalized.";
        thankYouMessage.setText(message);
    }

    @FXML
    private void handleMainMenuButtonAction(ActionEvent event) {
        GuestDAO guestDAO = new GuestDAO();
        RoomDAO roomDAO = new RoomDAO();
        ReservationDAO reservationDAO = new ReservationDAO();

        try {
            // STEP 1: Add the guest and get the new guest ID
            int guestId = guestDAO.addGuest(
                    this.guest.getFirstName(),
                    this.guest.getLastName(),
                    this.guest.getEmail(),
                    this.guest.getPhoneNumber(),
                    this.room.getRoomNumber()
            );

            if (guestId != -1) {
                // STEP 2: Save the reservation details using the new guest's ID
                reservationDAO.addReservation(
                        guestId,
                        this.room.getRoomNumber(),
                        this.checkInDate.toString(),
                        this.checkOutDate.toString()
                );
            }

            // STEP 3: Update the room's status
            roomDAO.updateRoomStatus(this.room.getRoomNumber(), false);

            FXMLLoader loader = new FXMLLoader(Main.class.getResource("Welcome.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) mainMenuButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Hotel Reservation System - KioskInn");
            stage.show();

        } catch (SQLException e) {
            e.printStackTrace();
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Database Error");
            alert.setHeaderText("Failed to save booking");
            alert.setContentText("There was an issue saving your booking to the database. Please try again.");
            alert.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}