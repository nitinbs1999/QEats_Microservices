package com.qeats.restaurant.model;

import java.time.Instant;
import java.util.Map;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.*;

@Document(collection = "orders")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {

    @Id
    private String id;

    private String userId;
    private Map<String, Integer> items;
    private double totalAmount;

    private OrderStatus status;
    private Instant createdAt;
}
