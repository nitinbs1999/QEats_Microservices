package com.qeats.restaurant.service;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.qeats.restaurant.client.CartClient;
import com.qeats.restaurant.kafka.OrderCreatedEvent;
import com.qeats.restaurant.kafka.OrderProducer;
import com.qeats.restaurant.model.Order;
import com.qeats.restaurant.model.OrderStatus;
import com.qeats.restaurant.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CartClient cartClient;

    @Autowired
    private OrderProducer orderProducer;

    public Order createOrder(String userId) {

        Map<String, Integer> cart = cartClient.getCart(userId);

        if (cart == null || cart.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        double total = cart.values().stream()
                .mapToInt(Integer::intValue)
                .sum() * 100; // mock pricing

        Order order = new Order();
        order.setUserId(userId);
        order.setItems(cart);
        order.setTotalAmount(total);
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(Instant.now());

        Order savedOrder = orderRepository.save(order);

        orderProducer.sendOrderCreatedEvent(
            new OrderCreatedEvent(
                savedOrder.getId(),
                userId,
                total
            )
        );

        return savedOrder;
    }

    public Optional<Order> getOrder(String orderId) {
      return orderRepository.findById(orderId);
    }

    public List<Order> getOrdersByUser(String userId) {
        return orderRepository.findByUserId(userId);
    }
}
