package com.sonal.ms.locations.bo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "Reservation")
public class ReservationBO {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private Long vehicleId;
    private String city;
    private String firstName;
    private String lastName;
    private String driverLicense;
    private String airportCode;
    private Date startDate;
    private Date endDate;
    private String vehicleMake;
    private String vehicleModel;
}
