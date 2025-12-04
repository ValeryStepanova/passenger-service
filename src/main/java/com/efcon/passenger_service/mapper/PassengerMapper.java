package com.efcon.passenger_service.mapper;


import com.efcon.api_gateway.dto.PassengerDto;
import com.efcon.passenger_service.entity.Passenger;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;


@Mapper
public interface PassengerMapper {
    PassengerMapper INSTANCE = Mappers.getMapper(PassengerMapper.class);

    PassengerDto toDto(Passenger passenger);
    Passenger toEntity(PassengerDto passengerDto);
}
