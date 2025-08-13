package ca.senecacollege.application.controller;

import ca.senecacollege.application.model.Guest;
import ca.senecacollege.application.model.Room;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class BookingConfirmationController {

    @FXML
    private TextArea bookingSummaryArea;
    @FXML
    private Button backButton;
    @FXML
    private Button confirmButton;

    private int numberOfGuests;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Room selectedRoom;
    private String fullName;
    private String phone;
    private String email;

    public void setBookingDetails(int numberOfGuests, LocalDate checkInDate, LocalDate checkOutDate, Room selectedRoom,
                                  String fullName, String phone, String email) {
        this.numberOfGuests = numberOfGuests;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.selectedRoom = selectedRoom;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        displayBookingSummary();
    }

    private void displayBookingSummary() {
        String summary = String.format(
                "--- Booking Summary ---\n" +
                        "Guest: %s\n" +
                        "Email: %s\n" +
                        "Phone: %s\n" +
                        "\n" +
                        "Room: %s (%s)\n" +
                        "Price per night: $%.2f\n" +
                        "Number of Guests: %d\n" +
                        "\n" +
                        "Check-in Date: %s\n" +
                        "Check-out Date: %s\n",
                fullName, email, phone,
                selectedRoom.getRoomNumber(), selectedRoom.getRoomType(), selectedRoom.getPricePerNight(), numberOfGuests,
                checkInDate, checkOutDate
        );
        bookingSummaryArea.setText(summary);
    }

    @FXML
    private void handleConfirmBookingButtonAction(ActionEvent event) {
        String[] names = fullName.split(" ", 2);
        String firstName = names.length > 0 ? names[0] : "";
        String lastName = names.length > 1 ? names[1] : "";

        Guest guest = new Guest(-1, firstName, lastName, email, phone, selectedRoom.getRoomNumber(), "Checked-in");

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/FinalConfirmation.fxml"));
            Parent root = loader.load();

            FinalConfirmationController controller = loader.getController();
            // CORRECTED LINE: Pass the check-in and check-out dates
            controller.setBookingDetails(guest, selectedRoom, checkInDate, checkOutDate);

            Stage stage = (Stage) confirmButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Booking Finalized");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleBackButtonAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/GuestInfoForm.fxml"));
            Parent root = loader.load();

            GuestInfoController controller = loader.getController();
            controller.setBookingDetails(numberOfGuests, checkInDate, checkOutDate, selectedRoom);

            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Guest Information");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}