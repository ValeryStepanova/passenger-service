package com.efcon.passenger_service.repository;

import com.efcon.passenger_service.dto.PassengerDto;
import com.efcon.passenger_service.entity.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface PassengerRepository extends JpaRepository<Passenger, Long> {
    Optional<Passenger> findByUuid(UUID uuid);
}
