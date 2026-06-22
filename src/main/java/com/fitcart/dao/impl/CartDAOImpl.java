package com.fitcart.dao.impl;

import com.fitcart.dao.CartDAO;
import com.fitcart.model.Cart;
import com.fitcart.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CartDAOImpl implements CartDAO {

    private Connection con;

    public CartDAOImpl() {
        con = DBConnection.getConnection();
    }

    @Override
    public boolean addToCart(Cart cart) {
        boolean status = false;
        try {
            // Check if product already exists in cart
            String checkSql = "SELECT * FROM cart WHERE user_id=? AND product_id=?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setInt(1, cart.getUserId());
            checkPs.setInt(2, cart.getProductId());

            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                // Update quantity
                String updateSql = "UPDATE cart SET quantity = quantity + ? WHERE user_id=? AND product_id=?";
                PreparedStatement ps = con.prepareStatement(updateSql);

                ps.setInt(1, cart.getQuantity());
                ps.setInt(2, cart.getUserId());
                ps.setInt(3, cart.getProductId());

                status = ps.executeUpdate() > 0;

            } else {
                // Insert new item
                String insertSql = "INSERT INTO cart (user_id, product_id, quantity) VALUES (?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(insertSql);

                ps.setInt(1, cart.getUserId());
                ps.setInt(2, cart.getProductId());
                ps.setInt(3, cart.getQuantity());

                status = ps.executeUpdate() > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public List<Cart> getCartByUserId(int userId) {
        List<Cart> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM cart WHERE user_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Cart cart = new Cart();
                cart.setId(rs.getInt("id"));
                cart.setUserId(rs.getInt("user_id"));
                cart.setProductId(rs.getInt("product_id"));
                cart.setQuantity(rs.getInt("quantity"));

                list.add(cart);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean updateCartItem(Cart cart) {
        boolean status = false;
        try {
            String sql = "UPDATE cart SET quantity=? WHERE user_id=? AND product_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, cart.getQuantity());
            ps.setInt(2, cart.getUserId());
            ps.setInt(3, cart.getProductId());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public boolean removeFromCart(int userId, int productId) {
        boolean status = false;
        try {
            String sql = "DELETE FROM cart WHERE user_id=? AND product_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setInt(2, productId);

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public boolean clearCart(int userId) {
        boolean status = false;
        try {
            String sql = "DELETE FROM cart WHERE user_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}