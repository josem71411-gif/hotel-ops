package com.pluralsight;

public class Room {

    private int numberOfBeds;
    private boolean occupied;
    private boolean dirty;
    private double price;

    public Room(int numberOfBeds, double price, boolean occupied, boolean dirty) {
        this.numberOfBeds = numberOfBeds;
        this.price = price;
        this.occupied = occupied;
        this.dirty = dirty;
    }
    public int getNumberOfBeds() {
        return numberOfBeds;
    }
    public double getPrice() {
        return price;
    }

    public boolean isOccupied() {
        return occupied;
    }
    public boolean isDirty() {
        return dirty;
    }
    //Derived
    public boolean isAvailable() {
        return !occupied && !dirty;
    }

}
