package com.fitcart.dao.impl;

import com.fitcart.dao.CategoryDAO;
import com.fitcart.model.Category;
import com.fitcart.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAOImpl implements CategoryDAO {

    private Connection con;

    public CategoryDAOImpl() {
        con = DBConnection.getConnection();
    }

    @Override
    public boolean addCategory(Category category) {
        boolean status = false;
        try {
            String sql = "INSERT INTO categories (name) VALUES (?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, category.getName());

            int rows = ps.executeUpdate();
            if (rows > 0) status = true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public List<Category> getAllCategories() {
        List<Category> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM categories";
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Category category = new Category();
                category.setId(rs.getInt("id"));
                category.setName(rs.getString("name"));

                list.add(category);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Category getCategoryById(int id) {
        Category category = null;
        try {
            String sql = "SELECT * FROM categories WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                category = new Category();
                category.setId(rs.getInt("id"));
                category.setName(rs.getString("name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return category;
    }

    @Override
    public boolean updateCategory(Category category) {
        boolean status = false;
        try {
            String sql = "UPDATE categories SET name=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, category.getName());
            ps.setInt(2, category.getId());

            int rows = ps.executeUpdate();
            if (rows > 0) status = true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public boolean deleteCategory(int id) {
        boolean status = false;
        try {
            String sql = "DELETE FROM categories WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows > 0) status = true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}