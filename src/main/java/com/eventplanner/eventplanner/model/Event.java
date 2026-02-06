package com.eventplanner.eventplanner.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "events")
@Data
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String customerUsername;
    private String eventName;
    private String eventType;         // Package
    private String eventDate;
    private String description;       // Add-ons
    private String customizePackage;  // Custom requests
    private String venue;
    private String status = "PENDING";
}
