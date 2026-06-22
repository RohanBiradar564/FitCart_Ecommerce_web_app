package com.fitcart.dao.impl;

import com.fitcart.dao.AddressDAO;
import com.fitcart.model.Address;
import com.fitcart.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AddressDAOImpl implements AddressDAO {

    private Connection con;

    public AddressDAOImpl() {
        con = DBConnection.getConnection();
    }

    @Override
    public boolean addAddress(Address address) {
        boolean status = false;
        try {
            String sql = "INSERT INTO addresses (user_id, full_address, city, pincode) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, address.getUserId());
            ps.setString(2, address.getFullAddress());
            ps.setString(3, address.getCity());
            ps.setString(4, address.getPincode());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public List<Address> getAddressesByUserId(int userId) {
        List<Address> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM addresses WHERE user_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Address address = new Address();
                address.setId(rs.getInt("id"));
                address.setUserId(rs.getInt("user_id"));
                address.setFullAddress(rs.getString("full_address"));
                address.setCity(rs.getString("city"));
                address.setPincode(rs.getString("pincode"));

                list.add(address);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Address getAddressById(int id) {
        Address address = null;
        try {
            String sql = "SELECT * FROM addresses WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                address = new Address();
                address.setId(rs.getInt("id"));
                address.setUserId(rs.getInt("user_id"));
                address.setFullAddress(rs.getString("full_address"));
                address.setCity(rs.getString("city"));
                address.setPincode(rs.getString("pincode"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return address;
    }

    @Override
    public boolean updateAddress(Address address) {
        boolean status = false;
        try {
            String sql = "UPDATE addresses SET full_address=?, city=?, pincode=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, address.getFullAddress());
            ps.setString(2, address.getCity());
            ps.setString(3, address.getPincode());
            ps.setInt(4, address.getId());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public boolean deleteAddress(int id) {
        boolean status = false;
        try {
            String sql = "DELETE FROM addresses WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}