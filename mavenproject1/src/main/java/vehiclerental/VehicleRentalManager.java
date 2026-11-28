/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiclerental;

/**
 *
 * @author butte
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.time.LocalDate;

public class VehicleRentalManager {

    private ArrayList<Vehicle> vehicles;
    private HashMap<String, Customer> customers;
    private ArrayList<Rental> rentals;

    // Constructor
    public VehicleRentalManager() {
        vehicles = new ArrayList<>();
        customers = new HashMap<>();
        rentals = new ArrayList<>();
    }

    // Add a vehicle
    public boolean addVehicle(Vehicle vehicle) {

        if (vehicle == null || searchVehicle(vehicle.getRegistrationNumber()) != null) {
            return false;
        }

        vehicles.add(vehicle);
        return true;
    }

    // Remove a vehicle
    public boolean removeVehicle(String registrationNumber) {

        Vehicle vehicle = searchVehicle(registrationNumber);

        if (vehicle == null || !vehicle.isAvailable()) {
            return false;
        }

        vehicles.remove(vehicle);
        return true;
    }

    // Search for a vehicle
    public Vehicle searchVehicle(String registrationNumber) {

        for (Vehicle v : vehicles) {
            if (v.getRegistrationNumber().equals(registrationNumber)) {
                return v;
            }
        }

        return null;
    }

    // Get all available vehicles
    public ArrayList<Vehicle> listAvailableVehicles() {

        ArrayList<Vehicle> available = new ArrayList<>();

        for (Vehicle v : vehicles) {
            if (v.isAvailable()) {
                available.add(v);
            }
        }

        return available;
    }

    // Add a customer
    public boolean addCustomer(Customer customer) {

        if (customer == null || customers.containsKey(customer.getid())) {
            return false;
        }

        customers.put(customer.getid(), customer);
        return true;
    }
    // Update an existing customer
public boolean updateCustomer(Customer customer) {

    if (customer == null || !customers.containsKey(customer.getid())) {
        return false;
    }

    customers.put(customer.getid(), customer);
    return true;
}

// Remove a customer
public boolean removeCustomer(String customerId) {

    if (!customers.containsKey(customerId)) {
        return false;
    }

    customers.remove(customerId);
    return true;
}

    // Search for a customer
    public Customer searchCustomer(String customerId) {

        return customers.get(customerId);
    }

    // Create a rental
    public Rental createRental(Customer customer, Vehicle vehicle,
                               LocalDate startDate, int numberOfDays) {

        if (customer == null || vehicle == null || startDate == null) {
            throw new IllegalArgumentException("Invalid rental information.");
        }

        if (!customers.containsKey(customer.getid())) {
            throw new IllegalArgumentException("Customer is not registered.");
        }

        if (searchVehicle(vehicle.getRegistrationNumber()) == null) {
            throw new IllegalArgumentException("Vehicle is not registered.");
        }

        if (!vehicle.isAvailable()) {
            throw new IllegalStateException("Vehicle is not available.");
        }

        if (numberOfDays < 1) {
            throw new IllegalArgumentException("Number of days must be at least 1.");
        }

        String rentalId = "R" + (rentals.size() + 1);

        Rental rental = new Rental(
            rentalId, customer, vehicle, startDate, numberOfDays
        );

        rentals.add(rental);

        return rental;
    }

    // Close a rental
    public boolean closeRental(String rentalId) {

        for (Rental r : rentals) {

            if (r.getRentalId().equals(rentalId)) {

                if (r.getStatus() != RentalStatus.ACTIVE) {
                    return false;
                }

                r.closeRental();
                return true;
            }
        }

        return false;
    }

    // Get all active rentals
    public ArrayList<Rental> getActiveRentals() {

        ArrayList<Rental> active = new ArrayList<>();

        for (Rental r : rentals) {
            if (r.getStatus() == RentalStatus.ACTIVE) {
                active.add(r);
            }
        }

        return active;
    }

    // Sort vehicles by daily rate
    public void sortVehiclesByDailyRate() {

        vehicles.sort(new VehicleRateComparator());
    }

    // Sort vehicles by brand
    public void sortVehiclesByBrand() {

        vehicles.sort(new VehicleBrandComparator());
    }

    // Get all vehicles
    public ArrayList<Vehicle> getAllVehicles() {

        return new ArrayList<>(vehicles);
    }

    // Get all customers
    public ArrayList<Customer> getAllCustomers() {

        return new ArrayList<>(customers.values());
    }

    // Get all rentals
    public ArrayList<Rental> getAllRentals() {

        return new ArrayList<>(rentals);
    }
}

