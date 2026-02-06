package com.eventplanner.eventplanner.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "venue_availability")
@Data
public class VenueAvailability {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String venueName;
    private LocalDate date;
    private int capacity;
    private int bookedCount = 0;
    private boolean isAvailable = true;
    
    @Column(length = 500)
    private String notes; // Reason for unavailability
}
