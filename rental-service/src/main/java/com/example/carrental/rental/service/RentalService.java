package com.example.carrental.rental.service;

import com.example.carrental.rental.client.*;
import com.example.carrental.rental.dto.ReservationRequestDTO;
import com.example.carrental.rental.event.ReservationConfirmedEvent;
import com.example.carrental.rental.model.Reservation;
import com.example.carrental.rental.model.ReservationStatus;
import com.example.carrental.rental.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
@Slf4j
public class RentalService {

    private final ReservationRepository reservationRepository;
    private final CarClient carClient;
    private final PaymentClient paymentClient;
    private final StreamBridge streamBridge;

    @Transactional
    public Reservation createReservation(ReservationRequestDTO request) {
        log.info("Creating reservation for carId: {}", request.getCarId());

        // 1. Validate Car Availability
        CarDTO car = carClient.getCar(request.getCarId());
        if (!"AVAILABLE".equals(car.getStatus())) {
            throw new RuntimeException("Car is not available");
        }

        // 2. Draft Booking (PENDING_PAYMENT)
        Reservation reservation = Reservation.builder()
                .carId(request.getCarId())
                .customerId(request.getCustomerId())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .status(ReservationStatus.PENDING_PAYMENT)
                .build();
        
        reservation = reservationRepository.save(reservation);

        // Calculate amount
        long days = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate());
        if (days <= 0) days = 1; // Minimum 1 day
        BigDecimal amount = car.getDailyPrice().multiply(BigDecimal.valueOf(days));

        // 3. Process Payment
        log.info("Processing payment of {} for reservationId: {}", amount, reservation.getId());
        PaymentRequestDTO paymentRequest = PaymentRequestDTO.builder()
                .reservationId(reservation.getId())
                .amount(amount)
                .paymentMethod(request.getPaymentMethod())
                .build();

        PaymentResponseDTO paymentResponse = paymentClient.processPayment(paymentRequest);

        // 4. Update Status based on Payment
        if ("AUTHORIZED".equals(paymentResponse.getStatus())) {
            reservation.setStatus(ReservationStatus.CONFIRMED);
            log.info("Reservation confirmed: {}", reservation.getId());
            
            ReservationConfirmedEvent event = ReservationConfirmedEvent.builder()
                    .reservationId(reservation.getId())
                    .carId(reservation.getCarId())
                    .customerId(reservation.getCustomerId())
                    .amount(amount)
                    .startDate(reservation.getStartDate())
                    .endDate(reservation.getEndDate())
                    .build();
            
            streamBridge.send("reservationConfirmed-out-0", event);
            log.info("Published ReservationConfirmedEvent for reservation: {}", reservation.getId());
        } else {
            reservation.setStatus(ReservationStatus.CANCELLED);
            log.warn("Payment failed for reservation: {}", reservation.getId());
        }

        return reservationRepository.save(reservation);
    }
}
