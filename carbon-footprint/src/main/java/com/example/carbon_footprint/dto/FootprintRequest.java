package com.example.carbon_footprint.dto;

import lombok.Data;

@Data
public class FootprintRequest {

    private String username;

    private boolean hasCar;
    private double carDistance;

    private boolean hasBike;
    private double bikeDistance;

    private double laptopHours;
    private double mobileHours;
}
