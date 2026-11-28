/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiclerental;

/**
 *
 * @author butte
 */

   
public class Truck extends Vehicle implements Insurable {

    
    private double loadCapacity;
    private double pricePerExtraKg;

    
    public Truck(String registrationNumber, String brand,
                 String model, int year, double dailyRate,
                 FuelType fuelType, double loadCapacity,
                 double pricePerExtraKg) {

        super(registrationNumber, brand, model, year,
              dailyRate, fuelType);

        setLoadCapacity(loadCapacity);
        setPricePerExtraKg(pricePerExtraKg);
    }

    
    public double getLoadCapacity() {
        return loadCapacity;
    }

    public double getPricePerExtraKg() {
        return pricePerExtraKg;
    }
public void setLoadCapacity(double loadCapacity) {
    if (!Double.isFinite(loadCapacity) || loadCapacity <= 0) {
        throw new IllegalArgumentException("Load capacity must be positive.");
    }
    this.loadCapacity = loadCapacity;
}

public void setPricePerExtraKg(double pricePerExtraKg) {
    if (!Double.isFinite(pricePerExtraKg) || pricePerExtraKg < 0) {
        throw new IllegalArgumentException("Extra kg price cannot be negative.");
    }
    this.pricePerExtraKg = pricePerExtraKg;
}
   
    @Override
    public double calculateInsurance() {
        return 20;
    }

   
    @Override
    public double calculateRentalCost(int days) {

        if (days < 1) {
            throw new IllegalArgumentException(
                "Days must be at least 1"
            );
        }

        return (getDailyRate() + calculateInsurance()) * days;
    }

    
    @Override
    public String displayInfo() {
        return super.displayInfo()
                + " Load Capacity: " + loadCapacity
                + " Price Per Extra Kg: " + pricePerExtraKg;
    }
}
 

