package com.efcon.passenger_service.service.impl;

import com.efcon.passenger_service.dto.PassengerDto;
import com.efcon.passenger_service.dto.request.CreatePassengerRequest;
import com.efcon.passenger_service.entity.Passenger;
import com.efcon.passenger_service.entity.enums.Status;
import com.efcon.passenger_service.mapper.PassengerMapper;
import com.efcon.passenger_service.repository.PassengerRepository;
import com.efcon.passenger_service.service.PassengerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PassengerServiceImpl implements PassengerService {
    private final PassengerRepository passengerRepository;

    @Override
    @Transactional
    public void deletePassenger(UUID uuid) {
        Passenger passenger = passengerRepository.findByUuid(uuid).orElseThrow();
        passenger.setStatus(Status.DELETED);
        passengerRepository.save(passenger);
    }

    @Override
    @Transactional
    public PassengerDto createPassenger(CreatePassengerRequest createPassenger) {
        PassengerDto passenger = PassengerDto.builder()
                .email(createPassenger.email())
                .phone(createPassenger.phone())
                .uuid(UUID.randomUUID().toString())
                .name(createPassenger.username())
                .status(Status.ACTIVE.toString())
                .build();
        passengerRepository.save(PassengerMapper.INSTANCE.toEntity(passenger));
        return passenger;
    }

    @Override
    @Transactional
    public PassengerDto updatePassenger(UUID uuid, CreatePassengerRequest createPassengerRequest) {
        Passenger passenger = passengerRepository.findByUuid(uuid).orElseThrow();
        passenger.setEmail(createPassengerRequest.email());
        passenger.setName(createPassengerRequest.username());
        passenger.setPhone(createPassengerRequest.email());
        return PassengerMapper.INSTANCE.toDto(passengerRepository.save(passenger));
    }

    @Override
    public Optional<PassengerDto> getPassengerByUuid(UUID uuid) {
        //TODO check exceptions (orElseThrow)
        return passengerRepository.findByUuid(uuid).map(PassengerMapper.INSTANCE::toDto);
    }

    @Override
    public Page<PassengerDto> getAllPassengers(Pageable pageable) {
        return passengerRepository.findAll(pageable).map(PassengerMapper.INSTANCE::toDto);
    }


}
