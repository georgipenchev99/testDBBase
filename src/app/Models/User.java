/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app.Models;

/**
 *
 * @author ivaylo.d.dimitrov
 */
//test change
public class User {
    private int userId;
    private String username;
    private String status;
    
    public User() {}
    
    public User(int userId, String username, String status) {
        this.userId = userId;
        this.username = username;
        this.status = status;
    }
    
    public String getStatus() {
        return this.status;
    }
}
