package com.eventplanner.eventplanner.repository;

import com.eventplanner.eventplanner.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByEventId(Long eventId);
    List<Review> findByUserId(Long userId);
    Optional<Review> findByEventIdAndUserId(Long eventId, Long userId);
    
    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.eventId = ?1")
    Double getAverageRatingForEvent(Long eventId);
}
