package com.qeats.restaurant.controller;

import java.util.List;
import java.util.Optional;

import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.qeats.restaurant.model.Order;
import com.qeats.restaurant.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;
    
    @PostMapping
    public Order create(@RequestParam String userId) {
        return orderService.createOrder(userId);
    }

    @GetMapping("/{orderId}")
    public Optional<Order> get(@PathVariable String orderId) {
        return orderService.getOrder(orderId);
    }

    @GetMapping("/user/{userId}")
    public List<Order> getByUser(@PathVariable String userId) {
        return orderService.getOrdersByUser(userId);
    }
}
