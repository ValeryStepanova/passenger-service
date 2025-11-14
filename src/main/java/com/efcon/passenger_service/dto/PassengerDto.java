package com.efcon.passenger_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Builder
@Data
@AllArgsConstructor
public class PassengerDto {
    @JsonIgnore
    private Long id;
    private String uuid;
    private String name;
    private String status;
    private String phone;
    private String email;
}
