package com.example.carrental.payment.dto;

import com.example.carrental.payment.model.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

public class PaymentDTO {

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Request {
        private Long reservationId;
        private BigDecimal amount;
        private String paymentMethod; // e.g., CREDIT_CARD
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Response {
        private Long paymentId;
        private PaymentStatus status;
        private String transactionId;
    }
}
