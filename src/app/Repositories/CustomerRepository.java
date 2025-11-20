package app.Repositories;

import app.Connect;
import java.sql.*;
import java.util.*;
import app.Models.*;

public class CustomerRepository {
    private Connection conn;
    
    public CustomerRepository(){
        conn = null;
    }
    
    public CustomerRepository(Connect conn){
        this.conn = conn.getConnection();
    }
    
    /**
     * Примерно обръщение към базата.
     * Извлича всички имена на клиенти и ги принтира в конзолата
     */
    public void sqlExample() throws SQLException{
        if(conn == null)
            return;
        
        String sql = "SELECT FirstName, LastName FROM Customers";

        //try с освобождаване на ресурси -> stmt и rs ще бъдат унищожени в края на блока
        try (Statement stmt = conn.createStatement(); 
             ResultSet rs = stmt.executeQuery(sql)) 
        {
            while(rs.next()){
               System.out.println(rs.getString("FirstName") + "\t" + rs.getString("LastName"));
            }
        } //stmt и rs се унищожават тук
    }
    
    /**
     * Примерно изхвърляне на изключение.
     * Изхвърля SQLException с модифицирано съобщение за грешка
     */
    public void sqlExceptionExample() throws SQLException{
        throw new SQLException("test error message");
    }
    
    public void deleteCustomer(int id) throws SQLException {
        if (conn == null)
            return;

        String sql = "DELETE FROM Customers WHERE CustomerId = ?";
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
        }
    }
    
    public ArrayList<Customer> loadCustomers(String filter) throws SQLException {
        if (conn == null)
            return null;
        
        var list = new ArrayList<Customer>();
        
        String sql = "SELECT CustomerId, FirstName, LastName, City, Country, Email FROM Customers";
        
        if (!filter.isBlank()) {
            sql += " WHERE " + filter;
        }
        
        try (Statement stmt = conn.createStatement(); 
            ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Customer c = new Customer();
                
                c.setCustomerId(rs.getInt("customerid"));
                c.setFirstName(rs.getString("firstname"));
                c.setLastName(rs.getString("lastname"));
                c.setCity(rs.getString("city"));
                c.setCountry(rs.getString("country"));
                c.setEmail(rs.getString("email"));

                list.add(c);
            }
        }
        
        return list;
    }
}
