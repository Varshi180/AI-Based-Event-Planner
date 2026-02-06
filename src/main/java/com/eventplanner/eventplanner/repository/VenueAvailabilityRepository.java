package com.eventplanner.eventplanner.repository;

import com.eventplanner.eventplanner.model.VenueAvailability;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface VenueAvailabilityRepository extends JpaRepository<VenueAvailability, Long> {
    Optional<VenueAvailability> findByVenueNameAndDate(String venueName, LocalDate date);
    List<VenueAvailability> findByDateBetween(LocalDate startDate, LocalDate endDate);
    List<VenueAvailability> findByVenueName(String venueName);
}
