package com.qeats.notification.service;

import org.springframework.stereotype.Service;

import com.qeats.notification.model.PaymentEvent;
import com.qeats.notification.model.PaymentStatua;

@Service
public class NotificationService {

    public void notifyUser(PaymentEvent event) {

        if (event.getStatus() == PaymentStatua.SUCCESS) {
            System.out.println(
                "EMAIL: Your order " + event.getOrderId() + " has been CONFIRMED 🎉"
            );
        } else {
            System.out.println(
                "EMAIL: Your order " + event.getOrderId() + " has FAILED ❌"
            );
        }
    }
}
