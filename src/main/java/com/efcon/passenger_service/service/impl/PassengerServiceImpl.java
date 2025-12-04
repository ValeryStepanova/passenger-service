package com.efcon.passenger_service.service.impl;

import com.efcon.api_gateway.dto.PassengerDto;
import com.efcon.api_gateway.dto.request.CreatePassengerRequest;
import com.efcon.api_gateway.enums.Status;
import com.efcon.passenger_service.entity.Passenger;
import com.efcon.passenger_service.mapper.PassengerMapper;
import com.efcon.passenger_service.repository.PassengerRepository;
import com.efcon.passenger_service.service.PassengerService;
import com.efcon.passenger_service.utils.Exceptions;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PassengerServiceImpl implements PassengerService {
    private final PassengerRepository passengerRepository;

    @Override
    @Transactional
    public void deletePassenger(UUID uuid) {
        Passenger passenger = passengerRepository.findByUuid(uuid).orElseThrow(() -> new EntityNotFoundException(Exceptions.NOT_FOUND + uuid));
        passenger.setStatus(Status.DELETED);
        passengerRepository.save(passenger);
    }

    @Override
    @Transactional
    public PassengerDto createPassenger(CreatePassengerRequest createPassenger) {
        PassengerDto passenger = PassengerDto.builder()
                .email(createPassenger.email())
                .phone(createPassenger.phone())
                .name(createPassenger.username())
                .status(Status.ACTIVE.toString())
                .build();
        passengerRepository.save(PassengerMapper.INSTANCE.toEntity(passenger));
        return passenger;
    }

    @Override
    @Transactional
    public PassengerDto updatePassenger(UUID uuid, CreatePassengerRequest createPassengerRequest) {
        Passenger passenger = passengerRepository.findByUuid(uuid).orElseThrow(() -> new EntityNotFoundException(Exceptions.NOT_FOUND + uuid));
        passenger.setEmail(createPassengerRequest.email());
        passenger.setName(createPassengerRequest.username());
        passenger.setPhone(createPassengerRequest.email());
        return PassengerMapper.INSTANCE.toDto(passengerRepository.save(passenger));
    }

    @Override
    public PassengerDto getPassengerByUuid(UUID uuid) {
        return passengerRepository.findByUuid(uuid)
                .map(PassengerMapper.INSTANCE::toDto)
                .orElseThrow(() -> new EntityNotFoundException(Exceptions.NOT_FOUND + uuid));
    }


    @Override
    public Page<PassengerDto> getAllPassengers(Pageable pageable) {
        return passengerRepository.findAll(pageable).map(PassengerMapper.INSTANCE::toDto);
    }


}
