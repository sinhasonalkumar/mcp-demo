package com.sonal.ai.mcp_demo.client;

import com.sonal.ai.mcp_demo.vo.Reservation;
import com.sonal.ai.mcp_demo.vo.Vehicle;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Service
public class ReservationServiceClient {

    private RestTemplate restTemplate;

    public List<Reservation> getAllReservations(){
        return restTemplate.getForObject("http://localhost:8083/reservations",  List.class);
    }

    public List<Reservation> getReservationsByAirport(String airportCode){
        return  restTemplate.getForObject("http://localhost:8083/reservations/filter/" + airportCode,  List.class);
    }

    public Reservation getReservationByReservationId(UUID reservationId){
        return  restTemplate.getForObject("http://localhost:8083/reservations/" + reservationId,  Reservation.class);
    }

    public Reservation createReservation(String airportCode, String city, Long vehicleId, String vehicleMake, String vehicleModel, String firstName, String lastName, String driverLicense, Date startData, Date endDate){
        Reservation reservation = new Reservation();
        reservation.setCity(city);
        reservation.setAirportCode(airportCode);
        reservation.setFirstName(firstName);
        reservation.setLastName(lastName);
        reservation.setDriverLicense(driverLicense);
        reservation.setStartDate(startData);
        reservation.setEndDate(endDate);
        reservation.setVehicleId(vehicleId);
        reservation.setVehicleMake(vehicleMake);
        reservation.setVehicleModel(vehicleModel);
        return restTemplate.postForObject("http://localhost:8083/reservations", reservation,   Reservation.class);
    }

    public Reservation updateReservation(UUID reservationId, String airportCode, String city, Long vehicleId, String vehicleMake, String vehicleModel, String firstName, String lastName, String driverLicense, Date startData, Date endDate){
        Reservation reservation = new Reservation();
        reservation.setCity(city);
        reservation.setAirportCode(airportCode);
        reservation.setFirstName(firstName);
        reservation.setLastName(lastName);
        reservation.setDriverLicense(driverLicense);
        reservation.setStartDate(startData);
        reservation.setEndDate(endDate);
        reservation.setVehicleId(vehicleId);
        reservation.setVehicleMake(vehicleMake);
        reservation.setVehicleModel(vehicleModel);
        restTemplate.put("http://localhost:8083/reservations/" + reservationId, reservation);
        reservation.setId(reservationId);
        return reservation;
    }

    public String cancelReservation(UUID reservationId) {
        restTemplate.delete("http://localhost:8083/reservations/" + reservationId);
        return "ReservationId=" + reservationId + " canceled";

    }

}
