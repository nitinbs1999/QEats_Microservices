package com.qeats.checkout_service.kafka;

import com.qeats.checkout_service.model.PaymentStatus;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentEvent {
    private String orderId;
    private PaymentStatus status;
}
