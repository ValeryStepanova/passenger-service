package com.efcon.passenger_service.kafka.dto.requests;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.util.UUID;
public record AddFeedBackRequest(UUID userId, String description, @Min(0) @Max(5) Integer rate) {
}
