/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package vehiclerental;

/**
 *
 * @author butte
 */
public interface Rentable {
    public void rent();
    public void returnVehical();
    public boolean isAvailable();
    public double calculateRentalCost(int days);
}
