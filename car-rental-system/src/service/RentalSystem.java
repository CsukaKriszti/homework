package service;

import model.Car;

import java.util.ArrayList;
import java.util.List;

public class RentalSystem {
    private final List<Car> availableCars = new ArrayList<>();


    public void addCar(Car car) {
        availableCars.add(car);
    }

    public void displayAvailableCars() {
        for (Car car : availableCars) {
            car.displayInfo();
        }
    }

    public Car findCarByPlateNumber(String plateNumber) {
        for (Car car : availableCars) {
            if (car.getPlateNumber().equalsIgnoreCase(plateNumber)) {
                return car;
            }
        }
        return null;
    }

    public void rentCar(Car car, int days) {
        double cost = car.getRentPrice() * days;
        System.out.format("The cost of renting the %s for %d day(s) is %.1f HUF.%n",
                car.getBrand().getDisplayName(), days, cost);
    }
}