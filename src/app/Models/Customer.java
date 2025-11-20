/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app.Models;

/**
 *
 * @author ivaylo.d.dimitrov
 */
public class Customer {
    private int customerId;
    private String firstName;
    private String lastName;
    private String city;
    private String country;
    private String email;
    
    public Object[] getProperties() {
        return new Object[] { this.customerId, this.firstName, this.lastName, this.city, this.country, this.email };
    }
    
    public int getCustomerId() {
        return this.customerId;
    }
    
    public void setCustomerId(int customerId){
        this.customerId = customerId;
    }
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }
    public void setLastName(String lastName){
        this.lastName = lastName;
    }
    public void setCity(String city){
        this.city = city;
    }
    public void setCountry(String country){
        this.country = country;
    }
    public void setEmail(String email){
        this.email = email;
    }
    
    @Override
    public String toString(){
        return firstName + " " + lastName;
    }
}