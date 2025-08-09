package com.sonal.ai.mcp_demo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Reservation {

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
