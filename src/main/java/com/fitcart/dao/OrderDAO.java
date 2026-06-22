package com.fitcart.dao;

import com.fitcart.model.Order;
import java.util.List;

public interface OrderDAO {

    boolean placeOrder(Order order);

    Order getOrderById(int id);

    List<Order> getOrdersByUserId(int userId);

    List<Order> getAllOrders();

    boolean updateOrderStatus(int orderId, String status);
}