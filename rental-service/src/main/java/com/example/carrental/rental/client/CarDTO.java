package com.example.carrental.rental.client;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class CarDTO {
    private Long id;
    private String licensePlate;
    private BigDecimal dailyPrice;
    private String status; // AVAILABLE, RENTED, MAINTENANCE
}
