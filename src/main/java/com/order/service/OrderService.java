package com.order.service;

import com.order.entity.Orders;

import java.util.List;

public interface OrderService {
    List<Orders> getAllOrders();
    Orders createOrders(Orders orders);
}
