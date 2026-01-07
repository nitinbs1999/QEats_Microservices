package com.qeats.restaurant.kafka;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentEvent {
    private String orderId;
    private PaymentStatus status;
}
