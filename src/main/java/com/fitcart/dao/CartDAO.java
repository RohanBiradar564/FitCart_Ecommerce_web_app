package com.fitcart.dao;

import com.fitcart.model.Cart;
import java.util.List;

public interface CartDAO {

    boolean addToCart(Cart cart);

    List<Cart> getCartByUserId(int userId);

    boolean updateCartItem(Cart cart);

    boolean removeFromCart(int userId, int productId);

    boolean clearCart(int userId);
}