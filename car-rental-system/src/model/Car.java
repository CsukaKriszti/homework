package model;

public class Car extends Vehicle {

    private final Brand brand;
    private final String model;

    public Car(String plateNumber, double rentPrice, Brand brand, String model) {
        super(plateNumber, rentPrice);
        this.brand = brand;
        this.model = model;
    }

    @Override
    public void displayInfo() {
        System.out.println(brand + ", " + model + ", " + getPlateNumber() + ", " + getRentPrice());
    }

    @Override
    public double calculateRentalCost(int days) {
        return getRentPrice() * days;
    }

    public Brand getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }
}