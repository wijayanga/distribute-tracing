package com.app.controller;

import com.app.model.Order;
import com.app.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/place")
    public ResponseEntity<String> placeOrder(
            @RequestParam String customerId,
            @RequestParam String productId,
            @RequestParam int quantity) {
        try {
            Order order = orderService.createOrder(customerId, productId, quantity);
            return ResponseEntity.ok("Order " + order.getId() + " placed and inventory reserved. Status: " + order.getStatus());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Order failed: " + e.getMessage());
        }
    }

    @GetMapping("/list")
    public ResponseEntity<String> listOrder() {
        try {
            return ResponseEntity.ok("List all orders");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Order failed: " + e.getMessage());
        }
    }
}
