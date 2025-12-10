package com.example.carrental.rental.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ReservationRequestDTO {
    private Long carId;
    private Long customerId;
    private LocalDate startDate;
    private LocalDate endDate;
    private String paymentMethod;
}
