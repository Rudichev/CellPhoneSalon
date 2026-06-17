package com.CellPhoneSalon.data.repositories;

import com.CellPhoneSalon.data.DataStore;
import com.CellPhoneSalon.data.interfaces.IOrderRepository;
import com.CellPhoneSalon.model.Order;
import java.util.*;
import java.util.stream.Collectors;

public class OrderRepository implements IOrderRepository {
    private DataStore dataStore = DataStore.getInstance();

    @Override
    public Order findById(int id) {
        return dataStore.getOrders().get(id);
    }

    @Override
    public List<Order> findByUserId(int userId) {
        return dataStore.getOrders().values().stream()
                .filter(o -> o.getUserId() == userId)
                .collect(Collectors.toList());
    }

    @Override
    public List<Order> findAll() {
        return new ArrayList<>(dataStore.getOrders().values());
    }

    @Override
    public Order save(Order order) {
        if (order.getId() == 0) {
            order.setId(dataStore.getNextOrderId());
        }
        dataStore.getOrders().put(order.getId(), order);
        return order;
    }

    @Override
    public boolean updateStatus(int orderId, String status) {
        Order order = dataStore.getOrders().get(orderId);
        if (order != null) {
            order.setStatus(status);
            return true;
        }
        return false;
    }
}
