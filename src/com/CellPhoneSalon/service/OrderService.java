package com.CellPhoneSalon.service;

import com.CellPhoneSalon.data.repositories.*;
import com.CellPhoneSalon.model.*;
import java.util.*;

public class OrderService {
    private OrderRepository orderRepository = new OrderRepository();
    private OrderItemRepository orderItemRepository = new OrderItemRepository();
    private ProductRepository productRepository = new ProductRepository();
    private UserRepository userRepository = new UserRepository();
    private TransactionRepository transactionRepository = new TransactionRepository();

    public Order createSimOrder(int userId, String passportData, String address,
                                String deliveryTime, Integer tariffId) throws Exception {

        User user = userRepository.findById(userId);
        if (user == null) {
            throw new Exception("Пользователь не найден");
        }

        if (!passportData.matches("\\d{4}\\s\\d{6}")) {
            throw new Exception("Неверный формат паспортных данных. Используйте: 1234 567890");
        }

        double deliveryCost = calculateDeliveryCost(address);

        Order order = new Order();
        order.setUserId(userId);
        order.setOrderDate(new Date());
        order.setStatus("new");
        order.setType("sim");
        order.setDeliveryAddress(address);
        order.setDeliveryTime(deliveryTime);
        order.setDeliveryCost(deliveryCost);
        order.setTotalAmount(deliveryCost);
        order = orderRepository.save(order);

        OrderItem item = new OrderItem();
        item.setOrderId(order.getId());
        item.setProductId(null);
        Map<String, Object> simData = new HashMap<>();
        simData.put("passport", passportData);
        simData.put("tariffId", tariffId != null ? tariffId : 0);
        item.setSimOrderData(simData);
        item.setQuantity(1);
        item.setPrice(0.0);
        orderItemRepository.save(item);

        Transaction transaction = new Transaction();
        transaction.setUserId(userId);
        transaction.setType("expense");
        transaction.setAmount(deliveryCost);
        transaction.setDescription("Доставка SIM-карты заказ #" + order.getId());
        transaction.setCategory("other");
        transaction.setDate(new Date());
        transactionRepository.save(transaction);

        return order;
    }

    private double calculateDeliveryCost(String address) {
        if (address.toLowerCase().contains("москва")) {
            return 150.0;
        } else if (address.toLowerCase().contains("спб") || address.toLowerCase().contains("санкт-петербург")) {
            return 200.0;
        } else {
            return 350.0;
        }
    }

    public List<Order> getUserOrders(int userId) {
        return orderRepository.findByUserId(userId);
    }

    public boolean cancelOrder(int orderId) throws Exception {
        Order order = orderRepository.findById(orderId);
        if (order == null) {
            throw new Exception("Заказ не найден");
        }
        if (!"new".equals(order.getStatus())) {
            throw new Exception("Невозможно отменить заказ в статусе: " + order.getStatus());
        }
        return orderRepository.updateStatus(orderId, "cancelled");
    }
}
