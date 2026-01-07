package com.qeats.restaurant.kafka;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.qeats.restaurant.model.Order;
import com.qeats.restaurant.model.OrderStatus;
import com.qeats.restaurant.repository.OrderRepository;

@Component
public class PaymentSuccessConsumer {

    @Autowired
    private OrderRepository orderRepository;

    @KafkaListener(
        topics = "payment-success",
        groupId = "order-group"
    )
    public void handleSuccess(PaymentEvent event) {

           Order order = orderRepository.findById(event.getOrderId())
                .orElseThrow();

        order.setStatus(OrderStatus.CONFIRMED);
        orderRepository.save(order);
    }
}
