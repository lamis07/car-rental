/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiclerental;

/**
 *
 * @author butte
 */
public class Car extends Vehicle implements Insurable {
  private int Numberofdoors;
  private boolean airConditioning;
  
public Car(String registrationNumber, String brand,String model, int year, double dailyRate,FuelType fueltype, int Numberofdoors,boolean airConditioning){
    super(registrationNumber, brand, model, year, dailyRate, fueltype);
   setNumberOfDoors(Numberofdoors);
setAirConditioning(airConditioning);
}  
public int getNumberOfDoors() {
        return Numberofdoors;
    }

    public boolean hasAirConditioning() {
        return airConditioning;
    }

    public void setNumberOfDoors(int numberOfDoors) {
    if (numberOfDoors <= 0) {
        throw new IllegalArgumentException("Number of doors must be positive.");
    }
    this.Numberofdoors = numberOfDoors;
}

public void setAirConditioning(boolean airConditioning) {
    this.airConditioning = airConditioning;
}
    
    @Override
    public double calculateInsurance() {
        return 10;
    }

    @Override
    public double calculateRentalCost(int days) {
        if (days < 1) {
            throw new IllegalArgumentException("Days must be at least 1");
        }

        return (getDailyRate() + calculateInsurance()) * days;
    }

    @Override
    public String displayInfo() {
        return super.displayInfo() + " "
                + Numberofdoors + " doors "
                + "Air conditioning: " + airConditioning;
    }
}
