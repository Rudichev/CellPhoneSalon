package com.CellPhoneSalon.controller;

import com.CellPhoneSalon.dto.SimOrderRequest;
import com.CellPhoneSalon.model.Order;
import com.CellPhoneSalon.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/sim")
    public ResponseEntity<?> createSimOrder(@RequestBody SimOrderRequest request) {
        try {
            Order order = orderService.createSimOrder(
                    request.getUserId(),
                    request.getPassportData(),
                    request.getAddress(),
                    request.getDeliveryTime(),
                    request.getTariffId()
            );
            return ResponseEntity.ok(order);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserOrders(@PathVariable int userId) {
        try {
            List<Order> orders = orderService.getUserOrders(userId);
            return ResponseEntity.ok(orders);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/cancel/{orderId}")
    public ResponseEntity<?> cancelOrder(@PathVariable int orderId) {
        try {
            boolean result = orderService.cancelOrder(orderId);
            return ResponseEntity.ok(result ? "Заказ отменён" : "Не удалось отменить заказ");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
