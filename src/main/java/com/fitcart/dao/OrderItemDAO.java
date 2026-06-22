package com.fitcart.dao;

import com.fitcart.model.OrderItem;
import java.util.List;

public interface OrderItemDAO {

    boolean addOrderItem(OrderItem item);

    List<OrderItem> getItemsByOrderId(int orderId);
}