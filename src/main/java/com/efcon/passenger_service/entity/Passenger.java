package com.efcon.passenger_service.entity;


import com.efcon.api_gateway.enums.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "passengers")
@Getter
@Setter
public class Passenger {
    @Id
    @Column(nullable = false, updatable = false)
    private UUID uuid = UUID.randomUUID();

    @Column(nullable = false)
    private String name;

    @Column
    private String email;

    @Column
    private String phone;

    @Column
    @Enumerated(EnumType.STRING)
    private Status status;
}
