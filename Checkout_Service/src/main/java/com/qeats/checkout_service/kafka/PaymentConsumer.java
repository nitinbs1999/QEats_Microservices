package com.qeats.checkout_service.kafka;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.qeats.checkout_service.service.PaymentService;

@Component
public class PaymentConsumer {

    @Autowired
    private PaymentService paymentService;

    @KafkaListener(
        topics = "order-created",
        groupId = "checkout-group"
    )
    public void consume(OrderCreatedEvent event) {
        paymentService.processPayment(event);
    }
}
