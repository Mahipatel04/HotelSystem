package ca.senecacollege.application.model;

import javafx.beans.property.*;

public class Room {

    private final StringProperty roomNumber;
    private final StringProperty roomType;
    private final DoubleProperty pricePerNight;
    private final IntegerProperty capacity;
    // Add the property for isAvailable
    private final BooleanProperty isAvailable;

    // Corrected constructor to include isAvailable
    public Room(String roomNumber, String roomType, double pricePerNight, int capacity, boolean isAvailable) {
        this.roomNumber = new SimpleStringProperty(roomNumber);
        this.roomType = new SimpleStringProperty(roomType);
        this.pricePerNight = new SimpleDoubleProperty(pricePerNight);
        this.capacity = new SimpleIntegerProperty(capacity);
        this.isAvailable = new SimpleBooleanProperty(isAvailable);
    }

    // Getters for properties
    public String getRoomNumber() { return roomNumber.get(); }
    public StringProperty roomNumberProperty() { return roomNumber; }

    public String getRoomType() { return roomType.get(); }
    public StringProperty roomTypeProperty() { return roomType; }

    public double getPricePerNight() { return pricePerNight.get(); }
    public DoubleProperty pricePerNightProperty() { return pricePerNight; }

    public int getCapacity() { return capacity.get(); }
    public IntegerProperty capacityProperty() { return capacity; }

    // Add the missing getter for the isAvailable property
    public boolean getIsAvailable() { return isAvailable.get(); }
    public BooleanProperty isAvailableProperty() { return isAvailable; }

    // Add a setter for isAvailable, as it needs to be updated
    public void setIsAvailable(boolean isAvailable) {
        this.isAvailable.set(isAvailable);
    }
}