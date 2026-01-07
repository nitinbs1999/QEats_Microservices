package com.qeats.checkout_service.kafka;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.qeats.checkout_service.model.PaymentStatus;

@Component
public class PaymentProducer {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    private static final String TOPIC_SUCCESS = "payment-success";
    private static final String TOPIC_FAILED = "payment-failed";

    public void publishPaymentResult(PaymentEvent event) {
        String topic = event.getStatus() == PaymentStatus.SUCCESS
                ? TOPIC_SUCCESS
                : TOPIC_FAILED;

        kafkaTemplate.send(topic, event.getOrderId(), event);
    }
}
