package com.example.carrental.rental.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "payment-service")
public interface PaymentClient {
    
    @PostMapping("/api/v1/payments")
    PaymentResponseDTO processPayment(@RequestBody PaymentRequestDTO request);
}
