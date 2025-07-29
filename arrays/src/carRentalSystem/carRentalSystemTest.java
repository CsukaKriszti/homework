package carRentalSystem;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class carRentalSystemTest {

    @Test
    void returnRentCar(){
    Car car = new Car("EFD434", 12000,Brand.TRABANT,"P70");
    double price = car.calculateRentalCost(10);
        Assertions.assertEquals(120000, price);
    }
}