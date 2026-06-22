package com.fitcart.util;

import java.sql.Connection;
import java.sql.Statement;
import com.fitcart.util.DBConnection;

public class DBInit {
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();
            
            // Create Cart table
            String createCart = "CREATE TABLE IF NOT EXISTS cart (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "user_id INT," +
                    "product_id INT," +
                    "quantity INT," +
                    "FOREIGN KEY (user_id) REFERENCES users(id)," +
                    "FOREIGN KEY (product_id) REFERENCES products(id)" +
                    ")";
            stmt.executeUpdate(createCart);
            System.out.println("Cart table created.");
            
            // Create Addresses table
            String createAddresses = "CREATE TABLE IF NOT EXISTS addresses (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "user_id INT," +
                    "full_address TEXT," +
                    "city VARCHAR(100)," +
                    "pincode VARCHAR(20)," +
                    "FOREIGN KEY (user_id) REFERENCES users(id)" +
                    ")";
            stmt.executeUpdate(createAddresses);
            System.out.println("Addresses table created.");
            
            System.out.println("Done.");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
