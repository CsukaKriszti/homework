package ui;

import model.Brand;
import model.Car;
import service.RentalSystem;

public class Main {
    public static void main(String[] args) {
        RentalSystem rs = new RentalSystem();

        Car car = new Car("ABC123", 12000, Brand.BMW, "M135 xDrive");
        Car car1 = new Car("GTH676", 1000, Brand.TRABANT, "P70");
        Car car2 = new Car("HJU765", 15000, Brand.MERCEDES, "S-class");

        rs.addCar(car);
        rs.addCar(car1);
        rs.addCar(car2);

        rs.displayAvailableCars();
        System.out.println();
        rs.rentCar(car, 10);
        rs.rentCar(car1, 5);
        rs.rentCar(car2, 2);
    }
}