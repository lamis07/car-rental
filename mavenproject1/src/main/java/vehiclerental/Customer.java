/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiclerental;

/**
 *
 * @author butte
 */
public class Customer extends parsone {
 private String drivingLicenseNumber;
 private int loyaltyPoint;
 
  public Customer(String id , String fullname ,String phone ,String email ,String drivingLicenseNumber ){
   super(id, fullname ,phone ,email);
   this.drivingLicenseNumber = drivingLicenseNumber;
   this.loyaltyPoint = 0;
  }
  public String getdrivingLicenseNumber(){
      return drivingLicenseNumber;
  }
  public int getloyaltyPoint(){
      return loyaltyPoint;
  }
  public void addloyaltyPoint(int point){
     if (point < 0) {
        throw new IllegalArgumentException(
            "Loyalty points cannot be negative."
        );
    } 
     loyaltyPoint += point;
  }
   @Override
    public String displayinfo() {
        return super.displayinfo() + " "
                + drivingLicenseNumber + " "
                + loyaltyPoint;
    }
}
