package com.eventplanner.eventplanner.repository;

import com.eventplanner.eventplanner.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByUserId(Long userId);
    List<Payment> findByEventId(Long eventId);
}
