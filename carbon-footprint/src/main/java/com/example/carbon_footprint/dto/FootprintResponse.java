package com.example.carbon_footprint.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FootprintResponse {
    private String username;
    private double daily;
    private double weekly;
    private String message;
}
