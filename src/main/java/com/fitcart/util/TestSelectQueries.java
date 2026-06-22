package com.fitcart.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TestSelectQueries {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        try {

            // 🟢 1. PRODUCTS WITH CATEGORY
            System.out.println("---- PRODUCTS WITH CATEGORY ----");
            String productQuery = "SELECT p.id, p.name, p.price, c.name AS category " +
                                  "FROM products p JOIN categories c ON p.category_id = c.id";

            PreparedStatement ps1 = con.prepareStatement(productQuery);
            ResultSet rs1 = ps1.executeQuery();

            while (rs1.next()) {
                System.out.println(
                        rs1.getInt("id") + " | " +
                        rs1.getString("name") + " | " +
                        rs1.getDouble("price") + " | " +
                        rs1.getString("category")
                );
            }

            // 🟢 2. USER CART
            System.out.println("\n---- USER CART (User ID = 1) ----");
            String cartQuery = "SELECT u.name, p.name AS product, c.quantity, p.price " +
                               "FROM cart c " +
                               "JOIN users u ON c.user_id = u.id " +
                               "JOIN products p ON c.product_id = p.id " +
                               "WHERE u.id = ?";

            PreparedStatement ps2 = con.prepareStatement(cartQuery);
            ps2.setInt(1, 1);
            ResultSet rs2 = ps2.executeQuery();

            while (rs2.next()) {
                System.out.println(
                        rs2.getString("name") + " | " +
                        rs2.getString("product") + " | Qty: " +
                        rs2.getInt("quantity") + " | Price: " +
                        rs2.getDouble("price")
                );
            }

            // 🟢 3. USER ORDERS
            System.out.println("\n---- USER ORDERS (User ID = 1) ----");
            String orderQuery = "SELECT * FROM orders WHERE user_id = ?";

            PreparedStatement ps3 = con.prepareStatement(orderQuery);
            ps3.setInt(1, 1);
            ResultSet rs3 = ps3.executeQuery();

            while (rs3.next()) {
                System.out.println(
                        "Order ID: " + rs3.getInt("id") +
                        " | Total: " + rs3.getDouble("total_amount") +
                        " | Status: " + rs3.getString("status")
                );
            }

            // 🟢 4. ORDER DETAILS
            System.out.println("\n---- ORDER DETAILS (Order ID = 1) ----");
            String orderDetailsQuery = "SELECT p.name, oi.quantity, oi.price " +
                                       "FROM order_items oi " +
                                       "JOIN products p ON oi.product_id = p.id " +
                                       "WHERE oi.order_id = ?";

            PreparedStatement ps4 = con.prepareStatement(orderDetailsQuery);
            ps4.setInt(1, 1);
            ResultSet rs4 = ps4.executeQuery();

            while (rs4.next()) {
                System.out.println(
                        rs4.getString("name") + " | Qty: " +
                        rs4.getInt("quantity") + " | Price: " +
                        rs4.getDouble("price")
                );
            }

            // 🟢 5. REVIEWS
            System.out.println("\n---- REVIEWS (Product ID = 1) ----");
            String reviewQuery = "SELECT u.name, r.rating, r.comment " +
                                 "FROM reviews r " +
                                 "JOIN users u ON r.user_id = u.id " +
                                 "WHERE r.product_id = ?";

            PreparedStatement ps5 = con.prepareStatement(reviewQuery);
            ps5.setInt(1, 1);
            ResultSet rs5 = ps5.executeQuery();

            while (rs5.next()) {
                System.out.println(
                        rs5.getString("name") + " | Rating: " +
                        rs5.getInt("rating") + " | " +
                        rs5.getString("comment")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}