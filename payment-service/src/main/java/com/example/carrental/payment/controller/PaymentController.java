package com.example.carrental.payment.controller;

import com.example.carrental.payment.dto.PaymentDTO;
import com.example.carrental.payment.model.Payment;
import com.example.carrental.payment.model.PaymentStatus;
import com.example.carrental.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentRepository paymentRepository;

    @PostMapping
    public PaymentDTO.Response processPayment(@RequestBody PaymentDTO.Request request) {
        // Simulate network delay
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        PaymentStatus status;
        if (request.getAmount().compareTo(new BigDecimal("1000")) > 0) {
            status = PaymentStatus.FAILED;
        } else {
            status = PaymentStatus.AUTHORIZED;
        }

        Payment payment = Payment.builder()
                .reservationId(request.getReservationId())
                .amount(request.getAmount())
                .currency("USD")
                .provider("MOCK_PROVIDER")
                .status(status)
                .txTime(LocalDateTime.now())
                .build();

        paymentRepository.save(payment);

        return PaymentDTO.Response.builder()
                .paymentId(payment.getId())
                .status(status)
                .transactionId(UUID.randomUUID().toString())
                .build();
    }
}
