package com.example.carrental.rental.controller;

import com.example.carrental.rental.dto.ReservationRequestDTO;
import com.example.carrental.rental.model.Reservation;
import com.example.carrental.rental.service.RentalService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rentals")
@RequiredArgsConstructor
public class RentalController {

    private final RentalService rentalService;

    @PostMapping
    public Reservation createReservation(@RequestBody ReservationRequestDTO request) {
        return rentalService.createReservation(request);
    }
}
