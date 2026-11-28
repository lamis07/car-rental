/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiclerental;

/**
 *
 * @author butte
 */
public abstract class parsone {
    private String id;
    private String fullname;
    private String phone;
    private String email;
    
    public parsone (String id,String fullname ,String phone ,String email){
        this.id =id;
        this.fullname = fullname;
        this.phone = phone;
        this.email = email;
    }
    public String getid(){
        return id;
    }
    public String getname(){
        return fullname;
    }
    public String getphone(){
        return phone;
    }
    public void  setphone(String phone){
        if ( phone == null || phone.trim().isEmpty()){
            throw new IllegalArgumentException("Phone cannot be empty");
         }

     this.phone = phone;
     }
    public String getemail(){
        return email;
    }
    public void setemail(String email){
        if ( email == null || email.isEmpty()|| !email.contains("@")){
            throw new IllegalArgumentException("email cannot be empty");
         }
        
        this.email = email;
    }    
    public String displayinfo(){
        
    return "ID: " + id +
           "\nName: " + fullname +
           "\nPhone: " + phone +
           "\nEmail: " + email;

    }
}

