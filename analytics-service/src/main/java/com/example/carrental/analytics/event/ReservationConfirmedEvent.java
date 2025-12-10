package com.example.carrental.analytics.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReservationConfirmedEvent {
    private Long reservationId;
    private Long carId;
    private Long customerId;
    private BigDecimal amount;
    private LocalDate startDate;
    private LocalDate endDate;
}
