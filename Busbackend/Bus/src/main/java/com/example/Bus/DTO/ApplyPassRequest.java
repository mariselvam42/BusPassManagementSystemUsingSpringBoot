package com.example.Bus.DTO;

import lombok.Data;

import java.time.LocalDate;
@Data
public class ApplyPassRequest {
    private String route;
    private LocalDate startDate;
    private LocalDate endDate;
    private String email;

    // getters & setters
}
