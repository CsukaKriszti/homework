package test;

import model.Brand;
import model.Car;
import service.RentalSystem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestCarRentalSystem {

    @Test
    void returnRentCar() {
        Car car = new Car("ABC123", 12000, Brand.TRABANT, "P70");
        double actual = car.calculateRentalCost(10);
        Assertions.assertEquals(120000, actual);

    }

    @Test
    void addsCarToSystem() {
        RentalSystem system = new RentalSystem();
        system.addCar(new Car("ABC123", 10000, Brand.TRABANT, "P70"));
        Assertions.assertNotNull(system.findCarByPlateNumber("ABC123"));
    }

    @Test
    void findCarReturnsCorrectCar() {
        RentalSystem system = new RentalSystem();
        system.addCar(new Car("ABC123", 15000, Brand.BMW, "M135 xDrive"));
        Assertions.assertEquals("ABC123", system.findCarByPlateNumber("ABC123").getPlateNumber());
    }

    @Test
    void findCarReturnsNullWhenNotFound() {
        RentalSystem system = new RentalSystem();
        Car found = system.findCarByPlateNumber("ABC123");
        Assertions.assertNull(found);
    }

    @Test
    void constructorSetsFields() {
        Car car = new Car("ABC123", 8000, Brand.MERCEDES, "S-class");
        Assertions.assertEquals("ABC123", car.getPlateNumber());
        Assertions.assertEquals(8000, car.getRentPrice());
        Assertions.assertEquals(Brand.MERCEDES, car.getBrand());
        Assertions.assertEquals("S-class", car.getModel());
    }
}