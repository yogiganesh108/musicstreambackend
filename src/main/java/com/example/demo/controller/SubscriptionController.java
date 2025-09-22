package com.example.demo.controller;

import com.example.demo.model.Subscription;
import com.example.demo.model.User;
import com.example.demo.repository.SubscriptionRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;

    public SubscriptionController(SubscriptionRepository subscriptionRepository, UserRepository userRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.userRepository = userRepository;
    }

    // ✅ Create a subscription for a user
    @PostMapping("/create")
    public Subscription createSubscription(
            @RequestParam Long userId,
            @RequestParam Subscription.SubscriptionType type
    ) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Subscription subscription = new Subscription();
        subscription.setUser(user);
        subscription.setType(type);
        subscription.setStartDate(LocalDate.now());

        // Set end date based on subscription type
        switch (type) {
            case PREMIUM -> subscription.setEndDate(LocalDate.now().plusMonths(1));
            case FAMILY -> subscription.setEndDate(LocalDate.now().plusMonths(1));
            case FREE -> subscription.setEndDate(LocalDate.now().plusYears(5));
        }

        subscription.setStatus(Subscription.SubscriptionStatus.ACTIVE);

        return subscriptionRepository.save(subscription);
    }

    // ✅ Get all subscriptions
    @GetMapping
    public List<Subscription> getAllSubscriptions() {
        return subscriptionRepository.findAll();
    }

    // ✅ Get subscription by ID
    @GetMapping("/{id}")
    public Subscription getSubscription(@PathVariable Long id) {
        return subscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));
    }

    // ✅ Update subscription status (EXPIRED, CANCELED, etc.)
    @PutMapping("/{id}/status")
    public Subscription updateStatus(@PathVariable Long id, @RequestParam Subscription.SubscriptionStatus status) {
        Subscription subscription = subscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));
        subscription.setStatus(status);
        return subscriptionRepository.save(subscription);
    }

    // ✅ Delete subscription
    @DeleteMapping("/{id}")
    public String deleteSubscription(@PathVariable Long id) {
        if (!subscriptionRepository.existsById(id)) {
            throw new RuntimeException("Subscription not found");
        }
        subscriptionRepository.deleteById(id);
        return "Subscription deleted successfully";
    }
}
