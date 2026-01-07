package com.qeats.checkout_service.repository;



import org.springframework.data.geo.Distance;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.qeats.checkout_service.model.PaymentTransaction;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository
        extends MongoRepository<PaymentTransaction, String> {
}

