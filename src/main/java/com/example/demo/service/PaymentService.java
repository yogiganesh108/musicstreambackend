package com.example.demo.service;

import com.example.demo.model.Payment;
import com.example.demo.model.Subscription;
import com.example.demo.model.User;
import com.example.demo.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public Payment makePayment(User user, Subscription subscription, Double amount, Payment.PaymentMethod method) {
        Payment payment = new Payment();
        payment.setUser(user);
        payment.setSubscription(subscription);
        payment.setAmount(amount);
        payment.setPaymentDate(LocalDateTime.now());
        payment.setMethod(method);
        return paymentRepository.save(payment);
    }

    public List<Payment> getPaymentsByUser(User user) {
        return paymentRepository.findByUser(user);
    }

    public List<Payment> getPaymentsBySubscription(Subscription subscription) {
        return paymentRepository.findBySubscription(subscription);
    }
}
