package com.example.demo.repository;

import com.example.demo.model.Payment;
import com.example.demo.model.Subscription;
import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByUser(User user);
    List<Payment> findBySubscription(Subscription subscription);
    List<Payment> findByUserId(Long userId);
}
