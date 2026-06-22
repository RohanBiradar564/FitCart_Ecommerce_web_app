package com.fitcart.dao;

import com.fitcart.model.Product;
import java.util.List;

public interface ProductDAO {

    boolean addProduct(Product product);

    Product getProductById(int id);

    List<Product> getAllProducts();

    List<Product> getProductsByCategory(int categoryId);

    List<Product> searchProducts(String keyword);

    boolean updateProduct(Product product);

    boolean deleteProduct(int id);
}