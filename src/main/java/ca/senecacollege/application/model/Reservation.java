package ca.senecacollege.application.model;

public class Reservation {
    private int reservationID;
    private int guestID;
    private String roomNumber;
    private String checkInDate;
    private String checkOutDate;

    public Reservation(int reservationID, int guestID, String roomNumber, String checkInDate, String checkOutDate) {
        this.reservationID = reservationID;
        this.guestID = guestID;
        this.roomNumber = roomNumber;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    // Getters for all fields
    public int getReservationID() { return reservationID; }
    public int getGuestID() { return guestID; }
    public String getRoomNumber() { return roomNumber; }
    public String getCheckInDate() { return checkInDate; }
    public String getCheckOutDate() { return checkOutDate; }
}