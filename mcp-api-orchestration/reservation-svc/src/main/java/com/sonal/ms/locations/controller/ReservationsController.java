package com.sonal.ms.locations.controller;

import com.sonal.ms.locations.bo.ReservationBO;
import com.sonal.ms.locations.service.ReservationsService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("/reservations")
public class ReservationsController {

    private ReservationsService reservationsService;

    @GetMapping
    public ResponseEntity<List<ReservationBO>> reservations(){
        return ResponseEntity.ok(reservationsService.getAllReservations());
    }

    @GetMapping("/filter/{airportCode}")
    public ResponseEntity<List<ReservationBO>> getReservationsByAirport(@PathVariable String airportCode){
        return ResponseEntity.ok(reservationsService.getReservationsByAirport(airportCode));
    }

    @GetMapping("/{reservationId}")
    public ResponseEntity<Optional<ReservationBO>> getReservationByReservationId(@PathVariable UUID reservationId){
        return ResponseEntity.ok(reservationsService.getReservationByReservationId(reservationId));
    }

    @PostMapping
    public ResponseEntity<ReservationBO> createReservation(@RequestBody ReservationBO reservationBO){
        return ResponseEntity.ok(reservationsService.createReservation(reservationBO));
    }

    @PutMapping("/{reservationId}")
    public ResponseEntity<ReservationBO> updateReservation(@PathVariable UUID reservationId, @RequestBody ReservationBO reservationBO){
        return ResponseEntity.ok(reservationsService.updateReservation(reservationId, reservationBO));
    }

    @DeleteMapping("/{reservationId}")
    public ResponseEntity<Boolean> cancelReservation(@PathVariable UUID reservationId){
        return ResponseEntity.ok(reservationsService.cancelReservation(reservationId));
    }
}
