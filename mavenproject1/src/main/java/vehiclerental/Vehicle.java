/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiclerental;

/**
 *
 * @author butte
 */
public abstract class Vehicle implements Rentable {
    private String registrationNumber;
    private String brand;
    private String model;
    private int year;
    private double dailyRate;
    private VehicleStatus status;
    private FuelType fueltype;
    
     public Vehicle(String registrationNumber, String brand,String model, int year, double dailyRate,FuelType fueltype){
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.dailyRate = dailyRate;
        this.fueltype = fueltype;
        this.status = VehicleStatus.AVAILABLE;
     }
      public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public VehicleStatus getStatus() {
        return status;
    }

    public FuelType getFuelType() {
        return fueltype;
    }
    

    public void setRegistrationNumber(String registrationNumber) {
    if (registrationNumber == null || registrationNumber.trim().isEmpty()) {
        throw new IllegalArgumentException("Registration number cannot be empty.");
    }
    this.registrationNumber = registrationNumber.trim();
}

public void setBrand(String brand) {
    if (brand == null || brand.trim().isEmpty()) {
        throw new IllegalArgumentException("Brand cannot be empty.");
    }
    this.brand = brand.trim();
}

public void setModel(String model) {
    if (model == null || model.trim().isEmpty()) {
        throw new IllegalArgumentException("Model cannot be empty.");
    }
    this.model = model.trim();
}

public void setYear(int year) {
    if (year <= 0 || year > java.time.Year.now().getValue()) {
        throw new IllegalArgumentException("Invalid vehicle year.");
    }
    this.year = year;
}

public void setDailyRate(double dailyRate) {
    if ( dailyRate <= 0) {
        throw new IllegalArgumentException("Daily rate must be positive.");
    }
    this.dailyRate = dailyRate;
}

public void setStatus(VehicleStatus status) {
    if (status == null) {
        throw new IllegalArgumentException("Vehicle status cannot be null.");
    }
    this.status = status;
}

public void setFuelType(FuelType fuelType) {
    if (fuelType == null) {
        throw new IllegalArgumentException("Fuel type cannot be null.");
    }
    this.fueltype = fuelType;
}
    @Override
    public void rent() {
        if (status != VehicleStatus.AVAILABLE) {
            throw new IllegalStateException("Vehicle is not available");
        }

        status = VehicleStatus.RENTED;
    }

    @Override
    public void returnVehical() {
        if (status != VehicleStatus.RENTED) {
            throw new IllegalStateException("Vehicle is not rented");
        }

        status = VehicleStatus.AVAILABLE;
    }

    @Override
    public boolean isAvailable() {
        return status == VehicleStatus.AVAILABLE;
    }

   
    @Override
    public abstract double calculateRentalCost(int days);

    
    public String displayInfo() {
        return registrationNumber + " " + brand + " "
                + model + " " + year + " " + dailyRate
                + " " + status + " " + fueltype;
    }
}
