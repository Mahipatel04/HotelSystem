package ca.senecacollege.application.dao;

import ca.senecacollege.application.database.DBConnection;
import ca.senecacollege.application.model.PaymentInfo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PaymentDAO {

    public PaymentInfo getPaymentInfo(int guestId) throws SQLException {
        // Corrected SQL query to match the table and column names in your initializer
        String sql = "SELECT p.TotalPayment, d.DiscountPercentage FROM Payments p " +
                "LEFT JOIN Discount d ON p.GuestID = d.GuestID " +
                "WHERE p.GuestID = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, guestId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    double totalPayment = rs.getDouble("TotalPayment");
                    double discountPercentage = rs.getDouble("DiscountPercentage");

                    double discountAmount = totalPayment * (discountPercentage / 100);

                    return new PaymentInfo(totalPayment, discountAmount);
                }
            }
        }
        return new PaymentInfo(0.0, 0.0);
    }
}