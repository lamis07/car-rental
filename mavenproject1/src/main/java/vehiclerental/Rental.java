/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiclerental;

/**
 *
 * @author butte
 */

import java.time.LocalDate;

public class Rental {

    // Attributes
    private String rentalId;
    private Customer customer;
    private Vehicle vehicle;
    private LocalDate startDate;
    private LocalDate endDate;
    private int numberOfDays;
    private RentalStatus status;
    private double totalCost;

    // Constructor
    public Rental(String rentalId, Customer customer,
                  Vehicle vehicle, LocalDate startDate,
                  int numberOfDays) {

        if (numberOfDays < 1) {
            throw new IllegalArgumentException(
                "Number of days must be at least 1"
            );
        }

        this.rentalId = rentalId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.startDate = startDate;
        this.numberOfDays = numberOfDays;

        this.endDate = startDate.plusDays(numberOfDays);
        this.status = RentalStatus.ACTIVE;

        // Mark the vehicle as rented
        this.vehicle.rent();

        // Calculate the rental cost
        this.totalCost = calculateTotalCost();
    }

    // Getters
    public String getRentalId() {
        return rentalId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public int getNumberOfDays() {
        return numberOfDays;
    }

    public RentalStatus getStatus() {
        return status;
    }

    public double getTotalCost() {
        return totalCost;
    }

    // Setter
    public void setStatus(RentalStatus status) {
        this.status = status;
    }

    // Calculate total rental cost
    public double calculateTotalCost() {
        return vehicle.calculateRentalCost(numberOfDays);
    }

    // Close a rental
    public void closeRental() {

        if (status != RentalStatus.ACTIVE) {
            throw new IllegalStateException(
                "Only active rentals can be closed"
            );
        }

        vehicle.returnVehical();
        status = RentalStatus.COMPLETED;
    }

    // Display rental details
    public String displayRentalDetails() {
        return "Rental ID: " + rentalId
                + "\nCustomer: " + customer.getname()
                + "\nVehicle: " + vehicle.getBrand()
                + " " + vehicle.getModel()
                + "\nStart Date: " + startDate
                + "\nEnd Date: " + endDate
                + "\nNumber of Days: " + numberOfDays
                + "\nStatus: " + status
                + "\nTotal Cost: " + totalCost;
    }
}

