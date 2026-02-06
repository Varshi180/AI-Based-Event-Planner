package com.eventplanner.eventplanner.repository;

import com.eventplanner.eventplanner.model.Event;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByCustomerUsername(String username);
    List<Event> findByStatus(String status);
}
