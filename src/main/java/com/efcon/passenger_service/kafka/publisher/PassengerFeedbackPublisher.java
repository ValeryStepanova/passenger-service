package com.efcon.passenger_service.kafka.publisher;

import lombok.RequiredArgsConstructor;
import org.example.PassengerFeedbackEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PassengerFeedbackPublisher {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendFeedback(PassengerFeedbackEvent event) {
        kafkaTemplate.send("passenger.feedback.submitted", event);
    }
}
