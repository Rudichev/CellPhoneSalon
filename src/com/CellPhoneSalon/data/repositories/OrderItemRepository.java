package com.CellPhoneSalon.data.repositories;

import com.CellPhoneSalon.data.DataStore;
import com.CellPhoneSalon.model.OrderItem;
import java.util.*;

public class OrderItemRepository {
    private DataStore dataStore = DataStore.getInstance();
    private int counter = 1;

    public OrderItem save(OrderItem item) {
        if (item.getId() == 0) {
            item.setId(counter++);
        }
        List<OrderItem> items = dataStore.getOrderItems()
                .computeIfAbsent(item.getOrderId(), k -> new ArrayList<>());
        items.add(item);
        return item;
    }

    public List<OrderItem> findByOrderId(int orderId) {
        return dataStore.getOrderItems().getOrDefault(orderId, new ArrayList<>());
    }
}
