package com.CellPhoneSalon.data.interfaces;

import com.CellPhoneSalon.model.Order;
import java.util.List;

public interface IOrderRepository {
    Order findById(int id);
    List<Order> findByUserId(int userId);
    List<Order> findAll();
    Order save(Order order);
    boolean updateStatus(int orderId, String status);
}
