package ca.senecacollege.application.controller;

import ca.senecacollege.application.dao.PaymentDAO;
import ca.senecacollege.application.dao.ReservationDAO;
import ca.senecacollege.application.model.Guest;
import ca.senecacollege.application.model.PaymentInfo;
import ca.senecacollege.application.model.Reservation;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class GuestDetailsController {

    @FXML
    private Label titleLabel;
    @FXML
    private Label nameLabel;
    @FXML
    private Label roomLabel;
    @FXML
    private Label statusLabel;
    @FXML
    private Label checkInDateLabel;
    @FXML
    private Label checkOutDateLabel;
    @FXML
    private Label totalPaymentLabel;
    @FXML
    private Label discountLabel;
    @FXML
    private Button backButton;

    private Guest currentGuest;
    private PaymentDAO paymentDAO = new PaymentDAO();
    private ReservationDAO reservationDAO = new ReservationDAO();

    public void setGuest(Guest guest) {
        this.currentGuest = guest;
        populateDetails();
    }

    private void populateDetails() {
        if (currentGuest != null) {
            titleLabel.setText("👤 Guest Details: " + currentGuest.getFullName());
            nameLabel.setText("Name: " + currentGuest.getFullName());
            roomLabel.setText("Room: " + currentGuest.getRoomNumber());
            statusLabel.setText("Status: " + currentGuest.getStatus());

            fetchReservationDates(currentGuest.getGuestID());
            fetchFinancialSummary(currentGuest.getGuestID());
        }
    }

    private void fetchReservationDates(int guestId) {
        try {
            List<Reservation> reservations = reservationDAO.getGuestReservations(guestId);
            if (!reservations.isEmpty()) {
                Reservation latestReservation = reservations.get(reservations.size() - 1);
                checkInDateLabel.setText("Check-in Date: " + latestReservation.getCheckInDate());
                checkOutDateLabel.setText("Check-out Date: " + latestReservation.getCheckOutDate());
            } else {
                checkInDateLabel.setText("Check-in Date: No reservation found");
                checkOutDateLabel.setText("Check-out Date: No reservation found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            checkInDateLabel.setText("Check-in Date: Error");
            checkOutDateLabel.setText("Check-out Date: Error");
        }
    }

    private void fetchFinancialSummary(int guestId) {
        try {
            PaymentInfo paymentInfo = paymentDAO.getPaymentInfo(guestId);

            totalPaymentLabel.setText(String.format("Total Payment: $%.2f", paymentInfo.getTotalPayment()));
            discountLabel.setText(String.format("Discount Applied: $%.2f", paymentInfo.getDiscountAmount()));
        } catch (SQLException e) {
            e.printStackTrace();
            totalPaymentLabel.setText("Total Payment: N/A");
            discountLabel.setText("Discount Applied: N/A");
        }
    }

    @FXML
    private void handleBackButtonAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelsystem/ReportPage.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) backButton.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Guest Report Preview");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}