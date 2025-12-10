package com.example.carrental.analytics.consumer;

import com.example.carrental.analytics.event.ReservationConfirmedEvent;
import com.example.carrental.analytics.model.OccupancyRecord;
import com.example.carrental.analytics.repository.OccupancyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.function.Consumer;

@Configuration
@RequiredArgsConstructor
@Slf4j
public class AnalyticsConsumer {

    private final OccupancyRepository occupancyRepository;

    @Bean
    public Consumer<ReservationConfirmedEvent> reservationConfirmed() {
        return event -> {
            log.info("Received ReservationConfirmedEvent: {}", event);

            long days = ChronoUnit.DAYS.between(event.getStartDate(), event.getEndDate());
            if (days <= 0) days = 1;
            
            BigDecimal dailyRevenue = event.getAmount().divide(BigDecimal.valueOf(days), 2, BigDecimal.ROUND_HALF_UP);

            LocalDate currentDate = event.getStartDate();
            while (!currentDate.isAfter(event.getEndDate().minusDays(1))) { // End date is exclusive in rental usually, but let's assume inclusive for now based on typical hotel/car logic, or exclusive. 
                // User said "start={date}&end={date}" for availability. Usually end date is drop off.
                // Let's assume [start, end) for occupancy.
                
                OccupancyRecord record = OccupancyRecord.builder()
                        .date(currentDate)
                        .carId(event.getCarId())
                        .dailyRevenue(dailyRevenue)
                        .build();
                
                occupancyRepository.save(record);
                currentDate = currentDate.plusDays(1);
            }
            log.info("Processed analytics for reservation: {}", event.getReservationId());
        };
    }
}
