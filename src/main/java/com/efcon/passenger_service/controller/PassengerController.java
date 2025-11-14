package com.efcon.passenger_service.controller;

import com.efcon.passenger_service.dto.PassengerDto;
import com.efcon.passenger_service.dto.request.CreatePassengerRequest;
import com.efcon.passenger_service.service.
        PassengerService;
import com.efcon.passenger_service.service.impl.PassengerServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/passengers")
@RequiredArgsConstructor
public class PassengerController {
    private final PassengerService passengerService;

    @GetMapping
    public Page<PassengerDto> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return passengerService.getAllPassengers(pageable);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public PassengerDto createPassenger(@Valid @RequestBody CreatePassengerRequest createPassengerRequest) {
        return passengerService.createPassenger(createPassengerRequest);
    }

    @DeleteMapping("/{uuid}")
    public void delete(@PathVariable UUID uuid) {
        passengerService.deletePassenger(uuid);
    }

    @PatchMapping("/{uuid}")
    public ResponseEntity<PassengerDto> update(@PathVariable UUID uuid, @RequestBody CreatePassengerRequest createPassengerRequest) {
        return ResponseEntity.ok(passengerService.updatePassenger(uuid, createPassengerRequest));
    }

    @GetMapping("{uuid}")
    public ResponseEntity<PassengerDto> getByUuid(@PathVariable UUID uuid){
        return ResponseEntity.ok(passengerService.getPassengerByUuid(uuid).get()); //orElseThrow
    }
}
