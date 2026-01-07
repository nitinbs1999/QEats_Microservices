package com.qeats.checkout_service.service;




import java.time.Instant;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.qeats.checkout_service.kafka.OrderCreatedEvent;
import com.qeats.checkout_service.kafka.PaymentEvent;
import com.qeats.checkout_service.kafka.PaymentProducer;
import com.qeats.checkout_service.model.PaymentStatus;
import com.qeats.checkout_service.model.PaymentTransaction;
import com.qeats.checkout_service.repository.PaymentRepository;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private PaymentProducer paymentProducer;

    public void processPayment(OrderCreatedEvent event) {

        boolean success = event.getAmount() < 1000; // mock logic

        PaymentTransaction txn = new PaymentTransaction();
        txn.setTransactionId(UUID.randomUUID().toString());
        txn.setOrderId(event.getOrderId());
        txn.setAmount(event.getAmount());
        txn.setStatus(success ? PaymentStatus.SUCCESS : PaymentStatus.FAILED);
        txn.setCreatedAt(Instant.now());

        paymentRepository.save(txn);

        paymentProducer.publishPaymentResult(
            new PaymentEvent(event.getOrderId(), txn.getStatus())
        );
    }
}
