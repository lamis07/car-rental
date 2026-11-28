/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiclerental;
import java.time.LocalDate;
/**
 *
 * @author butte
 */
public class main {
    public static void main(String[] args) {

        // 1. Create the manager
        VehicleRentalManager manager = new VehicleRentalManager();

        // 2. Create vehicles
        Car car = new Car(
            "CAR-001",
            "Toyota",
            "Corolla",
            2022,
            45.0,
            FuelType.HYBRID,
            4,
            true
        );

        Motorcycle motorcycle = new Motorcycle(
            "MOTO-001",
            "Yamaha",
            "MT-07",
            2023,
            30.0,
            FuelType.GASOLINE,
            true,
            700
        );

        Truck truck = new Truck(
            "TRUCK-001",
            "Volvo",
            "FH",
            2021,
            100.0,
            FuelType.DIESEL,
            12000.0,
            2.0
        );

        // 3. Add vehicles to the manager
        manager.addVehicle(car);
        manager.addVehicle(motorcycle);
        manager.addVehicle(truck);

        // 4. Create a customer
        Customer customer = new Customer(
            "CUST-001",
            "John Doe",
            "0550000000",
            "john@example.com",
            "LIC-001"
        );

        // 5. Add customer
        manager.addCustomer(customer);

        // 6. Display all vehicles
        System.out.println("===== ALL VEHICLES =====");

        for (Vehicle v : manager.getAllVehicles()) {
            System.out.println(v.displayInfo());
        }

        // 7. Display customer
        System.out.println("\n===== CUSTOMER =====");
        System.out.println(customer.displayinfo());

        // 8. Create a rental
        System.out.println("\n===== CREATE RENTAL =====");

        Rental rental = manager.createRental(
            customer,
            car,
            LocalDate.now(),
            3
        );

        System.out.println(rental.displayRentalDetails());

        // 9. Display available vehicles
        System.out.println("\n===== AVAILABLE VEHICLES =====");

        for (Vehicle v : manager.listAvailableVehicles()) {
            System.out.println(v.displayInfo());
        }

        // 10. Close the rental
        System.out.println("\n===== CLOSE RENTAL =====");

        boolean closed = manager.closeRental(rental.getRentalId());

        System.out.println("Rental closed: " + closed);

        // 11. Check vehicle availability again
        System.out.println("\n===== VEHICLE STATUS =====");

        System.out.println(
            "Car available: " + car.isAvailable()
        );
    }
}
