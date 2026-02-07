package model;

public abstract class Vehicle {

    private final String plateNumber;
    private final double rentPrice;

    public Vehicle(String plateNumber, double rentPrice) {
        this.plateNumber = plateNumber;
        this.rentPrice = rentPrice;
    }

    public abstract void displayInfo();

    public abstract double calculateRentalCost(int days);

    public String getPlateNumber() {
        return plateNumber;
    }

    public double getRentPrice() {
        return rentPrice;
    }
}