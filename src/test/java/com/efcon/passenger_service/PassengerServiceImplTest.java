package com.efcon.passenger_service;

import com.efcon.api_gateway.dto.PassengerDto;
import com.efcon.api_gateway.dto.request.CreatePassengerRequest;
import com.efcon.api_gateway.enums.Status;
import com.efcon.passenger_service.entity.Passenger;
import com.efcon.passenger_service.mapper.PassengerMapper;
import com.efcon.passenger_service.repository.PassengerRepository;
import com.efcon.passenger_service.service.impl.PassengerServiceImpl;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PassengerServiceImplTest {

    @Mock
    private PassengerRepository passengerRepository;

    @InjectMocks
    private PassengerServiceImpl passengerService;
    private UUID uuid;
    private Passenger passenger;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        uuid = UUID.randomUUID();
        passenger = new Passenger();
        passenger.setUuid(uuid);
        passenger.setName("Test User");
        passenger.setEmail("test@gmail.com");
        passenger.setPhone("123456789");
        passenger.setStatus(Status.ACTIVE);
    }

    @Test
    void testCreatePassenger() {
        CreatePassengerRequest request = new CreatePassengerRequest("Test User", "test@gmail.com", "123456789");

        when(passengerRepository.save(any(Passenger.class))).thenReturn(passenger);

        PassengerDto result = passengerService.createPassenger(request);

        assertEquals("Test User", result.getName());
        assertEquals("test@gmail.com", result.getEmail());
        assertEquals("123456789", result.getPhone());
        assertEquals(Status.ACTIVE.toString(), result.getStatus());

        verify(passengerRepository, times(1)).save(any(Passenger.class));
    }

    @Test
    void testGetPassengerByUuidFound() {
        when(passengerRepository.findByUuid(uuid)).thenReturn(Optional.of(passenger));

        PassengerDto result = passengerService.getPassengerByUuid(uuid);

        assertEquals("Test User", result.getName());
        assertEquals("test@gmail.com", result.getEmail());
    }

    @Test
    void testGetPassengerByUuidNotFound() {
        when(passengerRepository.findByUuid(uuid)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> passengerService.getPassengerByUuid(uuid));
    }

    @Test
    void testDeletePassenger() {
        when(passengerRepository.findByUuid(uuid)).thenReturn(Optional.of(passenger));

        passengerService.deletePassenger(uuid);

        verify(passengerRepository).save(passenger);
        assertEquals(Status.DELETED, passenger.getStatus());
    }

    @Test
    void testUpdatePassenger() {
        CreatePassengerRequest request = new CreatePassengerRequest("Updated User", "updated@gmail.com", "987654321");

        when(passengerRepository.findByUuid(uuid)).thenReturn(Optional.of(passenger));
        when(passengerRepository.save(any(Passenger.class))).thenReturn(passenger);

        PassengerDto result = passengerService.updatePassenger(uuid, request);

        assertEquals("Updated User", result.getName());
        assertEquals("updated@gmail.com", result.getEmail());
    }

    @Test
    void testGetAllPassengers() {
        PageRequest pageable = PageRequest.of(0, 10);
        when(passengerRepository.findAll(pageable)).thenReturn(new PageImpl<>(List.of(passenger)));

        Page<PassengerDto> result = passengerService.getAllPassengers(pageable);

        assertEquals(1, result.getTotalElements());
        assertEquals("Test User", result.getContent().get(0).getName());
    }
}
