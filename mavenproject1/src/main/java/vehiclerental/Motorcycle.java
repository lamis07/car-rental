/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiclerental;

/**
 *
 * @author butte
 */
public class Motorcycle extends Vehicle implements Insurable {
   private boolean hasHelmetincluded;
   private int enginecapacity;


    public Motorcycle(String registrationNumber, String brand,
                      String model, int year, double dailyRate,
                      FuelType fuelType,boolean hasHelmetincluded,int enginecapacity) {

        super(registrationNumber, brand, model, year,
              dailyRate, fuelType);
        setHasHelmetIncluded(hasHelmetincluded);
        setEngineCapacity(enginecapacity);
    }
    
    public void setHasHelmetIncluded(boolean hasHelmetIncluded) {
    this.hasHelmetincluded = hasHelmetIncluded;
}

public void setEngineCapacity(int engineCapacity) {
    if (engineCapacity <= 0) {
        throw new IllegalArgumentException("Engine capacity must be positive.");
    }
    this.enginecapacity = engineCapacity;
}

    @Override
    public double calculateInsurance() {
        return 5;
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
        return super.displayInfo()  + " | Helmet included: " + hasHelmetincluded
                + " | Engine capacity: " + enginecapacity + " cc";
    }
}
   

