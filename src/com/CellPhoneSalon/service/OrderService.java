package com.CellPhoneSalon.service;

import com.CellPhoneSalon.model.Order;
import com.CellPhoneSalon.model.OrderItem;
import com.CellPhoneSalon.model.Transaction;
import com.CellPhoneSalon.model.User;
import com.CellPhoneSalon.repository.OrderRepository;
import com.CellPhoneSalon.repository.OrderItemRepository;
import com.CellPhoneSalon.repository.TransactionRepository;
import com.CellPhoneSalon.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    private ObjectMapper objectMapper = new ObjectMapper();

    @Transactional
    public Order createSimOrder(int userId, String passportData, String address,
                                String deliveryTime, Integer tariffId) throws Exception {


        User user = userRepository.findById(userId)
                .orElseThrow(() -> new Exception("Пользователь не найден"));


        if (!validatePassport(passportData)) {
            throw new Exception("Неверный формат паспортных данных. Используйте: 1234 567890");
        }


        if (address == null || address.trim().isEmpty()) {
            throw new Exception("Адрес доставки обязателен для заполнения");
        }
        if (deliveryTime == null || deliveryTime.trim().isEmpty()) {
            throw new Exception("Время доставки обязательно для заполнения");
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
        item.setQuantity(1);
        item.setPrice(0.0);

        Map<String, Object> simData = new HashMap<>();
        simData.put("passport", passportData);
        simData.put("tariffId", tariffId != null ? tariffId : 0);
        item.setSimOrderData(objectMapper.writeValueAsString(simData));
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
        String lowerAddress = address.toLowerCase();
        if (lowerAddress.contains("москва") || lowerAddress.contains("moscow")) {
            return 150.0;
        } else if (lowerAddress.contains("спб") || lowerAddress.contains("санкт-петербург")) {
            return 200.0;
        } else {
            return 350.0;
        }
    }

    private boolean validatePassport(String passport) {
        if (passport == null || !passport.matches("\\d{4}\\s\\d{6}")) {
            return false;
        }
        String series = passport.substring(0, 4);
        return !series.startsWith("0");
    }

    public List<Order> getUserOrders(int userId) {
        return orderRepository.findByUserId(userId);
    }

    @Transactional
    public boolean cancelOrder(int orderId) throws Exception {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new Exception("Заказ не найден"));
        if (!"new".equals(order.getStatus())) {
            throw new Exception("Невозможно отменить заказ в статусе: " + order.getStatus());
        }
        order.setStatus("cancelled");
        orderRepository.save(order);
        return true;
    }
}