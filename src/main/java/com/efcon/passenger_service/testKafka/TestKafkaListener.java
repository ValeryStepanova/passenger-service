package com.efcon.passenger_service.testKafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class TestKafkaListener {

    @KafkaListener(topics = "test-topic", groupId = "passenger-test")
    public void listen(String message) {
        System.out.println("PASSENGER SERVICE RECEIVED: " + message);
    }
}