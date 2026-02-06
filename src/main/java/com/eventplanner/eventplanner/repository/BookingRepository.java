package com.eventplanner.eventplanner.repository;

import com.eventplanner.eventplanner.model.Booking;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByStatus(String status);
}
