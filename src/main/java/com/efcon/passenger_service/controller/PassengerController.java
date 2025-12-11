package com.efcon.passenger_service.controller;

import com.efcon.api_gateway.dto.PassengerDto;
import com.efcon.api_gateway.dto.request.CreatePassengerRequest;
import com.efcon.passenger_service.kafka.dto.requests.AddFeedBackRequest;
import com.efcon.passenger_service.kafka.publisher.PassengerFeedbackPublisher;
import com.efcon.passenger_service.service.PassengerService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.PassengerFeedbackEvent;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/passengers")
@RequiredArgsConstructor
public class PassengerController {
    //@Qualifier(value = "passengerServiceImpl")
    private final PassengerService passengerService;
    private final PassengerFeedbackPublisher passengerFeedbackPublisher;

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
    public PassengerDto update(@PathVariable UUID uuid, @RequestBody CreatePassengerRequest createPassengerRequest) {
        return passengerService.updatePassenger(uuid, createPassengerRequest);
    }

    @GetMapping("/{uuid}")
    public PassengerDto getByUuid(@PathVariable UUID uuid) {
        return passengerService.getPassengerByUuid(uuid);
    }

    @PostMapping("/trip/{tripId}/feedback")
    public void submitFeedback(
            @PathVariable UUID tripId,
            @RequestBody AddFeedBackRequest request
    ) {
        PassengerFeedbackEvent event = PassengerFeedbackEvent.builder()
                .description(request.description())
                .rate(request.rate())
                .tripId(tripId).build();

        passengerFeedbackPublisher.sendFeedback(event);
    }
}
