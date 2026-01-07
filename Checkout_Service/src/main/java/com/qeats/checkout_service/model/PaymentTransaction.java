package com.qeats.checkout_service.model;

import java.time.Instant;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.*;

@Document(collection = "transactions")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentTransaction {

    @Id
    private String transactionId;

    private String orderId;
    private double amount;
    private PaymentStatus status;
    private Instant createdAt;
}
