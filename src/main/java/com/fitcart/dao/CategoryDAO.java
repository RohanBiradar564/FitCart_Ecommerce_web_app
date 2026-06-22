package com.fitcart.dao;

import com.fitcart.model.Category;
import java.util.List;

public interface CategoryDAO {

    boolean addCategory(Category category);

    List<Category> getAllCategories();

    Category getCategoryById(int id);

    boolean updateCategory(Category category);

    boolean deleteCategory(int id);
}