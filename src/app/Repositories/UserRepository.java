/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app.Repositories;

import app.Connect;
import app.Models.*;
import java.sql.*;
import java.security.*;
import java.security.spec.*;
import java.util.*;
import javax.crypto.*;
import javax.crypto.spec.*;

/**
 *
 * @author ivaylo.d.dimitrov
 */
public class UserRepository {
    private Connection conn;
    
    private static final int SALT_LENGTH = 16;
    private static final int ITERATIONS = 65536;
    private static final int KEY_LENGTH = 256;
    
    public UserRepository(){
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:chinook.db");
        } 
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    
    public UserRepository(Connect conn){
        this.conn = conn.getConnection();
    }
    
    public User login(String username, char[] password) throws SQLException {
        if (conn == null)
            return null;

        String sql = "SELECT id, username, password, status, salt FROM users WHERE username = ?;";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                var storedHash = rs.getString("password");
                var salt = rs.getBytes("salt");

                var inputHash = getPasswordHash(password, salt);

                if (!storedHash.equals(inputHash)) {
                    return null;
                }
                
                return new User(rs.getInt("id"), rs.getString("username"), rs.getString("status"));
            }
        }
        
        return null;
    }
    
    public void register(String username, char[] password, String status) throws SQLException {
        if (conn == null)
            return;
        
        var salt = generateSalt();
        var hash = getPasswordHash(password, salt);
        
        String sql = "INSERT INTO users (username, password, salt, status) VALUES (?, ?, ?, ?);";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, hash.toString());
            ps.setBytes(3, salt);
            ps.setString(4, status);
            
            int rows = ps.executeUpdate();
        }
    }
    
    private byte[] generateSalt() {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[SALT_LENGTH];
        random.nextBytes(salt);
        
        return salt;
    }
    
    private String getPasswordHash(char[] password, byte[] salt) {
        try {
            KeySpec spec = new PBEKeySpec(password, salt, ITERATIONS, KEY_LENGTH);
            var factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        
            var hash = factory.generateSecret(spec).getEncoded();
            
            return Base64.getEncoder().encodeToString(hash);
        }
        catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new RuntimeException("Error while hashing password", e);
        }
    }
}
