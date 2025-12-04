package com.efcon.passenger_service.service;


import com.efcon.api_gateway.dto.PassengerDto;
import com.efcon.api_gateway.dto.request.CreatePassengerRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

public interface PassengerService {
    void deletePassenger(UUID uuid);

    PassengerDto createPassenger(CreatePassengerRequest createPassenger);

    PassengerDto updatePassenger(UUID uuid, CreatePassengerRequest createPassengerRequest);

    PassengerDto getPassengerByUuid(UUID uuid);

    Page<PassengerDto> getAllPassengers(Pageable pageable);

}
