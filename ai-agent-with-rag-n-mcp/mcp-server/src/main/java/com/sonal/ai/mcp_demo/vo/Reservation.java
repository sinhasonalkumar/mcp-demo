package com.sonal.ai.mcp_demo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

@Data
@AllArgsConstructor
public class Reservation {

    private UUID reservationId;
    private String firstName;
    private String lastName;
    private String driverLicense;
    private String airportCode;
    private Date startDate;
    private Date endDate;
    private Vehicle vehicle;
}
