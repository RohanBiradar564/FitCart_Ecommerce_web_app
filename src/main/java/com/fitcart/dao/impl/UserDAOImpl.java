package com.fitcart.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.fitcart.dao.UserDAO;
import com.fitcart.model.User;
import com.fitcart.util.DBConnection;

public class UserDAOImpl implements UserDAO {

    @Override
    public boolean registerUser(User user) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql =
            "INSERT INTO users(name,email,password,role) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, user.getName());

            ps.setString(2, user.getEmail());

            ps.setString(3, user.getPassword());

            ps.setString(4, "USER");

            int rows = ps.executeUpdate();

            if(rows > 0) {

                status = true;

                System.out.println("USER REGISTERED");
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return status;
    }

    @Override
    public User loginUser(String email, String password) {

        User user = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql =
            "SELECT * FROM users WHERE email=? AND password=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, email);

            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                user = new User();

                user.setId(rs.getInt("id"));

                user.setName(rs.getString("name"));

                user.setEmail(rs.getString("email"));

                user.setPassword(rs.getString("password"));

                user.setRole(rs.getString("role"));

                System.out.println("LOGIN SUCCESS");
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return user;
    }

    @Override
    public User getUserById(int id) {

        return null;
    }

    @Override
    public boolean updateUser(User user) {

        return false;
    }

    @Override
    public boolean deleteUser(int id) {

        return false;
    }

    @Override
    public List<User> getAllUsers() {
        List<User> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM users";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setRole(rs.getString("role"));
                user.setCreatedAt(rs.getString("created_at"));
                list.add(user);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}