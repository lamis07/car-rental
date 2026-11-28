/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiclerental;

/**
 *
 * @author butte
 */



import java.util.Comparator;

public class VehicleRateComparator implements Comparator<Vehicle> {

    @Override
    public int compare(Vehicle v1, Vehicle v2) {

        return Double.compare(
            v1.getDailyRate(),
            v2.getDailyRate()
        );
    }
}

