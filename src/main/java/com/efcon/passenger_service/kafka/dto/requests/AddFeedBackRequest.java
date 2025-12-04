package com.efcon.passenger_service.kafka.dto.requests;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record AddFeedBackRequest(String description,
                                 @Min(0) @Max(5) Integer rate) {
}
