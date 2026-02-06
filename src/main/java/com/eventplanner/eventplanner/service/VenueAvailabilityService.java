package com.eventplanner.eventplanner.service;

import com.eventplanner.eventplanner.model.VenueAvailability;
import com.eventplanner.eventplanner.repository.VenueAvailabilityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class VenueAvailabilityService {
    
    @Autowired
    private VenueAvailabilityRepository venueAvailabilityRepository;
    
    public boolean isVenueAvailable(String venueName, LocalDate date) {
        Optional<VenueAvailability> availability = 
            venueAvailabilityRepository.findByVenueNameAndDate(venueName, date);
        
        if (availability.isPresent()) {
            VenueAvailability va = availability.get();
            return va.isAvailable() && va.getBookedCount() < va.getCapacity();
        }
        return true; // If no record, assume available
    }
    
    public void markDateUnavailable(String venueName, LocalDate date, String reason) {
        VenueAvailability va = venueAvailabilityRepository
            .findByVenueNameAndDate(venueName, date)
            .orElse(new VenueAvailability());
        
        va.setVenueName(venueName);
        va.setDate(date);
        va.setAvailable(false);
        va.setNotes(reason);
        venueAvailabilityRepository.save(va);
    }
    
    public void markDateAvailable(String venueName, LocalDate date) {
        venueAvailabilityRepository.findByVenueNameAndDate(venueName, date)
            .ifPresent(va -> {
                va.setAvailable(true);
                va.setNotes(null);
                venueAvailabilityRepository.save(va);
            });
    }
    
    public void incrementBooking(String venueName, LocalDate date) {
        VenueAvailability va = venueAvailabilityRepository
            .findByVenueNameAndDate(venueName, date)
            .orElse(new VenueAvailability());
        
        if (va.getId() == null) {
            va.setVenueName(venueName);
            va.setDate(date);
            va.setCapacity(5); // Default capacity
        }
        va.setBookedCount(va.getBookedCount() + 1);
        venueAvailabilityRepository.save(va);
    }
    
    public List<VenueAvailability> getAvailabilityForMonth(LocalDate startDate, LocalDate endDate) {
        return venueAvailabilityRepository.findByDateBetween(startDate, endDate);
    }
    
    public List<VenueAvailability> getAllAvailability() {
        return venueAvailabilityRepository.findAll();
    }
    
    public void unblockDate(Long id) {
        venueAvailabilityRepository.findById(id).ifPresent(va -> {
            va.setAvailable(true);
            va.setNotes(null);
            venueAvailabilityRepository.save(va);
        });
    }
}