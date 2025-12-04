package com.efcon.passenger_service.kafka.listener;

import lombok.extern.slf4j.Slf4j;
import org.example.TripEventFinished;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TripKafkaListener {
    @KafkaListener(topics = "trip.finished", groupId = "passenger-service")
    public void onTripFinished(TripEventFinished event) {
        log.info("Пассажиру {} нужно оставить отзыв по поездке {}",
                event.getPassengerId(), event.getTripId());
    }
}
