package com.efcon.passenger_service.mapper;

import com.efcon.passenger_service.dto.PassengerDto;
import com.efcon.passenger_service.entity.Passenger;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;


@Mapper
public interface PassengerMapper {
    PassengerMapper INSTANCE = Mappers.getMapper(PassengerMapper.class);

    @Mapping(target = "id")
    PassengerDto toDto(Passenger passenger);
    @Mapping(target = "id")
    Passenger toEntity(PassengerDto passengerDto);
}
