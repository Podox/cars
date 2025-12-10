package com.example.carrental.rental.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "car-service")
public interface CarClient {
    // We can add a DTO for Car if needed, or just use Object/Map for simplicity in this demo
    // But better to use a DTO. I'll create a simple CarDTO in rental service.
    
    @GetMapping("/api/v1/cars/{id}")
    CarDTO getCar(@PathVariable("id") Long id);
}
