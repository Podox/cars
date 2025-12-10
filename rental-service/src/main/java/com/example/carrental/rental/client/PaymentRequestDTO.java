package com.example.carrental.rental.client;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
public class PaymentRequestDTO {
    private Long reservationId;
    private BigDecimal amount;
    private String paymentMethod;
}
