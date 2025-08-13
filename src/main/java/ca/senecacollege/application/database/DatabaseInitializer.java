package ca.senecacollege.application.database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initializeDatabase() {
        String guestTableSQL = "CREATE TABLE IF NOT EXISTS Guest (" +
                "GuestID INTEGER PRIMARY KEY AUTOINCREMENT," +
                "FirstName TEXT NOT NULL," +
                "LastName TEXT NOT NULL," +
                "Email TEXT UNIQUE," +
                "PhoneNumber TEXT UNIQUE," +
                "RoomNumber TEXT," +
                "Status TEXT," +
                "Feedback TEXT" +
                ");";

        String roomTableSQL = "CREATE TABLE IF NOT EXISTS Room (" +
                "RoomNumber TEXT PRIMARY KEY," +
                "RoomType TEXT NOT NULL," +
                "PricePerNight REAL NOT NULL," +
                "Capacity INTEGER," +
                "IsAvailable INTEGER NOT NULL" +
                ");";

        String discountTableSQL = "CREATE TABLE IF NOT EXISTS Discount (" +
                "DiscountID INTEGER PRIMARY KEY AUTOINCREMENT," +
                "GuestID INTEGER," +
                "DiscountPercentage REAL NOT NULL," +
                "Reason TEXT," +
                "FOREIGN KEY (GuestID) REFERENCES Guest(GuestID)" +
                ");";

        String paymentsTableSQL = "CREATE TABLE IF NOT EXISTS Payments (" +
                "PaymentID INTEGER PRIMARY KEY AUTOINCREMENT," +
                "GuestID INTEGER NOT NULL," +
                "TotalPayment REAL NOT NULL," +
                "PaymentDate TEXT NOT NULL," +
                "FOREIGN KEY (GuestID) REFERENCES Guest(GuestID)" +
                ");";

        String reservationTableSQL = "CREATE TABLE IF NOT EXISTS Reservation (" +
                "ReservationID INTEGER PRIMARY KEY AUTOINCREMENT," +
                "GuestID INTEGER NOT NULL," +
                "RoomNumber TEXT NOT NULL," +
                "CheckInDate TEXT NOT NULL," +
                "CheckOutDate TEXT NOT NULL," +
                "FOREIGN KEY (GuestID) REFERENCES Guest(GuestID)," +
                "FOREIGN KEY (RoomNumber) REFERENCES Room(RoomNumber)" +
                ");";

        // NEW: Admin table creation
        String adminTableSQL = "CREATE TABLE IF NOT EXISTS Admin (" +
                "AdminID INTEGER PRIMARY KEY AUTOINCREMENT," +
                "Username TEXT NOT NULL UNIQUE," +
                "Password TEXT NOT NULL" +
                ");";

        // NEW: 5 new guests and updated sample data
        String insertGuestSQL = "INSERT OR IGNORE INTO Guest (FirstName, LastName, Email, PhoneNumber, RoomNumber, Status) " +
                "VALUES ('John', 'Doe', 'john.doe@email.com', '123-456-7890', '101', 'Checked-in')," +
                "('Jane', 'Smith', 'jane.smith@email.com', '098-765-4321', '102', 'Checked-in')," +
                "('Michael', 'Johnson', 'michael.j@email.com', '111-222-3333', '103', 'Checked-in')," +
                "('Emily', 'Davis', 'emily.d@email.com', '444-555-6666', '104', 'Checked-in')," +
                "('Chris', 'Brown', 'chris.b@email.com', '777-888-9999', '105', 'Checked-in')," +
                "('Anna', 'Wilson', 'anna.w@email.com', '222-333-4444', NULL, 'Checked-out')," +
                "('Robert', 'Taylor', 'robert.t@email.com', '555-666-7777', NULL, 'Cancelled');";

        // NEW: 10 rooms with various types and availability
        String insertRoomSQL = "INSERT OR IGNORE INTO Room (RoomNumber, RoomType, PricePerNight, Capacity, IsAvailable) " +
                "VALUES ('101', 'Standard Single', 100.00, 1, 0)," +
                "('102', 'Standard Double', 150.00, 2, 0)," +
                "('103', 'Deluxe Double', 200.00, 3, 0)," +
                "('104', 'Deluxe Double', 200.00, 3, 0)," +
                "('105', 'Deluxe Single', 180.00, 1, 0)," +
                "('106', 'Executive Suite', 350.00, 4, 1)," +
                "('107', 'Standard Double', 150.00, 2, 1)," +
                "('108', 'Standard Single', 100.00, 1, 1)," +
                "('109', 'Presidential Suite', 1000.00, 4, 1)," +
                "('110', 'Standard Single', 100.00, 1, 1);";

        String insertPaymentsSQL = "INSERT OR IGNORE INTO Payments (GuestID, TotalPayment, PaymentDate) " +
                "VALUES (1, 300.00, '2025-08-07')," +
                "(2, 450.00, '2025-08-07')," +
                "(3, 600.00, '2025-08-07')," +
                "(4, 200.00, '2025-08-07')," +
                "(5, 540.00, '2025-08-07');";

        String insertDiscountsSQL = "INSERT OR IGNORE INTO Discount (GuestID, DiscountPercentage, Reason) " +
                "VALUES (1, 10.0, 'Loyalty')," +
                "(2, 15.0, 'Staff')," +
                "(3, 0.0, 'None')," +
                "(4, 0.0, 'None')," +
                "(5, 10.0, 'Weekend Promo');";

        // NEW: Reservations for the new guests
        String insertReservationSQL = "INSERT OR IGNORE INTO Reservation (GuestID, RoomNumber, CheckInDate, CheckOutDate) " +
                "VALUES (1, '101', '2025-08-01', '2025-08-07')," +
                "(2, '102', '2025-08-05', '2025-08-09')," +
                "(3, '103', '2025-08-07', '2025-08-10')," +
                "(4, '104', '2025-08-07', '2025-08-08')," +
                "(5, '105', '2025-08-05', '2025-08-08');";

        // NEW: Insert at least two admin accounts
        String insertAdminSQL = "INSERT OR IGNORE INTO Admin (Username, Password) " +
                "VALUES ('admin1', 'password123')," +
                "('admin2', 'securepass456');";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute(guestTableSQL);
            stmt.execute(roomTableSQL);
            stmt.execute(discountTableSQL);
            stmt.execute(paymentsTableSQL);
            stmt.execute(reservationTableSQL);
            stmt.execute(adminTableSQL); // Execute the new admin table creation
            System.out.println("All tables created successfully.");

            stmt.executeUpdate(insertGuestSQL);
            stmt.executeUpdate(insertRoomSQL);
            stmt.executeUpdate(insertPaymentsSQL);
            stmt.executeUpdate(insertDiscountsSQL);
            stmt.executeUpdate(insertReservationSQL);
            stmt.executeUpdate(insertAdminSQL); // Insert the new admin accounts
            System.out.println("Sample data inserted successfully.");

        } catch (SQLException e) {
            System.err.println("Error initializing database with data: " + e.getMessage());
        }
    }
}