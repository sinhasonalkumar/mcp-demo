package com.sonal.ai.mcp_demo.controller;

import com.sonal.ai.mcp_demo.client.LocationServiceClient;
import com.sonal.ai.mcp_demo.client.ReservationServiceClient;
import com.sonal.ai.mcp_demo.client.VehicleServiceClient;
import com.sonal.ai.mcp_demo.vo.Location;
import com.sonal.ai.mcp_demo.vo.Reservation;
import com.sonal.ai.mcp_demo.vo.Vehicle;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@AllArgsConstructor
@RestController
public class TestController {

    private LocationServiceClient locationServiceClient;
    private VehicleServiceClient vehicleServiceClient;
    private ReservationServiceClient reservationServiceClient;

    @GetMapping("/locations")
    public List<Location> getAllLocations(){
        return locationServiceClient.getAllLocations();
    }

    @GetMapping("/locations/{airportCode}")
    public ResponseEntity<Location> locations(@PathVariable String airportCode){
        return ResponseEntity.ok(locationServiceClient.getLocationByAirport(airportCode));
    }

    @PostMapping("/locations")
    public ResponseEntity<Location> locations(@RequestBody Location location){
        return ResponseEntity.ok(locationServiceClient.createLocation(location.getCity(), location.getAirportCode()));
    }

    @PutMapping("/locations/{locationId}")
    public ResponseEntity<Location> locations(@PathVariable Long locationId, @RequestBody  Location location){
        return ResponseEntity.ok(locationServiceClient.updateLocation(locationId, location.getCity(), location.getAirportCode()));
    }

    @DeleteMapping("/locations/{locationId}")
    public ResponseEntity<String> locations(@PathVariable Long locationId){
        return ResponseEntity.ok(locationServiceClient.deleteLocation(locationId));
    }


    @GetMapping("/vehicles")
    public List<Vehicle> getAllVehicles(){
        return vehicleServiceClient.getAllVehicles();
    }

    @GetMapping("/vehicles/{airportCode}")
    public ResponseEntity<List<Vehicle>> getVehiclesByAirport(@PathVariable String airportCode){
        return ResponseEntity.ok(vehicleServiceClient.getVehiclesByAirport(airportCode));
    }

    @PostMapping("/vehicles")
    public ResponseEntity<Vehicle> createVehicle(@RequestBody Vehicle vehicle){
        return ResponseEntity.ok(vehicleServiceClient.createVehicle(vehicle.getAirportCode(), vehicle.getMake(), vehicle.getModel(), vehicle.getPrice()));
    }

    @PutMapping("/vehicles/{locationId}")
    public ResponseEntity<Vehicle> updateVehicle(@PathVariable Long locationId, @RequestBody  Vehicle vehicle){
        return ResponseEntity.ok(vehicleServiceClient.updateVehicle(locationId, vehicle.getAirportCode(), vehicle.getMake(), vehicle.getModel(), vehicle.getPrice()));
    }

    @DeleteMapping("/vehicles/{locationId}")
    public ResponseEntity<String> deleteVehicle(@PathVariable Long locationId){
        return ResponseEntity.ok(vehicleServiceClient.deleteVehicle(locationId));
    }



    @GetMapping("/reservations")
    public ResponseEntity<List<Reservation>> reservations(){
        return ResponseEntity.ok(reservationServiceClient.getAllReservations());
    }

    @GetMapping("/reservations/filter/{airportCode}")
    public ResponseEntity<List<Reservation>> getReservationsByAirport(@PathVariable String airportCode){
        return ResponseEntity.ok(reservationServiceClient.getReservationsByAirport(airportCode));
    }

    @GetMapping("/reservations/{reservationId}")
    public ResponseEntity<Reservation> getReservationByReservationId(@PathVariable UUID reservationId){
        return ResponseEntity.ok(reservationServiceClient.getReservationByReservationId(reservationId));
    }

    @PostMapping("/reservations")
    public ResponseEntity<Reservation> createReservation(@RequestBody Reservation reservation){
        return ResponseEntity.ok(reservationServiceClient.createReservation(reservation.getAirportCode(), reservation.getCity(), reservation.getVehicleId(), reservation.getVehicleMake(), reservation.getVehicleModel(), reservation.getFirstName(), reservation.getLastName(), reservation.getDriverLicense(), reservation.getStartDate(), reservation.getEndDate()));
    }

    @PutMapping("/reservations/{reservationId}")
    public ResponseEntity<Reservation> updateReservation(@PathVariable UUID reservationId, @RequestBody Reservation reservation){
        return ResponseEntity.ok(reservationServiceClient.updateReservation(reservationId, reservation.getAirportCode(), reservation.getCity(), reservation.getVehicleId(), reservation.getVehicleMake(), reservation.getVehicleModel(), reservation.getFirstName(), reservation.getLastName(), reservation.getDriverLicense(), reservation.getStartDate(), reservation.getEndDate()));
    }

    @DeleteMapping("/reservations/{reservationId}")
    public ResponseEntity<String> cancelReservation(@PathVariable UUID reservationId){
        return ResponseEntity.ok(reservationServiceClient.cancelReservation(reservationId));
    }
}
