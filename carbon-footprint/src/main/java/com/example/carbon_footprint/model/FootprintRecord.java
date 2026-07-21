package com.example.carbon_footprint.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class FootprintRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private boolean hasCar;
    private double carDistance;

    private boolean hasBike;
    private double bikeDistance;

    private double laptopHours;
    private double mobileHours;

    private double dailyFootprint;
    private double weeklyFootprint;

    private LocalDateTime createdAt = LocalDateTime.now();
}
