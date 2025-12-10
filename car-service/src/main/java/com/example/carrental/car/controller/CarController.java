package com.example.carrental.car.controller;

import com.example.carrental.car.model.Car;
import com.example.carrental.car.model.CarStatus;
import com.example.carrental.car.repository.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
public class CarController {

    private final CarRepository carRepository;

    @PostMapping
    public Car addCar(@RequestBody Car car) {
        return carRepository.save(car);
    }

    @GetMapping("/{id}")
    public Car getCar(@PathVariable Long id) {
        return carRepository.findById(id).orElseThrow(() -> new RuntimeException("Car not found"));
    }

    @GetMapping("/available")
    public List<Car> getAvailableCars() {
        // Simplified availability check: just check status
        // In a real app, we would check reservations for the date range
        return carRepository.findByStatus(CarStatus.AVAILABLE);
    }
}
