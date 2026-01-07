package com.qeats.notification.kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.qeats.notification.model.PaymentEvent;
import com.qeats.notification.service.NotificationService;

@Component
public class NotificationConsumer {

    @Autowired
    private NotificationService notificationService;

    @KafkaListener(
        topics = {"payment-success", "payment-failed"},
        groupId = "notification-group"
    )
    public void consume(PaymentEvent event) {
        notificationService.notifyUser(event);
    }
}
