package com.sonal.ms.locations.service;

import com.sonal.ms.locations.bo.ReservationBO;
import com.sonal.ms.locations.repository.ReservationRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@AllArgsConstructor
@Service
public class ReservationsService {

    private ReservationRepository reservationRepository;

    public List<ReservationBO> getAllReservations() {
        return reservationRepository.findAll();
    }

    public List<ReservationBO> getReservationsByAirport(String airportCode){
        return  reservationRepository.findByAirportCode(airportCode);
    }

    public Optional<ReservationBO> getReservationByReservationId(UUID reservationId){
        return  reservationRepository.findById(reservationId);
    }

    public ReservationBO createReservation(ReservationBO reservationBO){
        return reservationRepository.save(reservationBO);
    }

    public ReservationBO updateReservation(UUID reservationId, ReservationBO reservationBO){
        reservationBO.setId(reservationId);
        return reservationRepository.save(reservationBO);
    }

    public Boolean cancelReservation(UUID reservationId) {
         reservationRepository.deleteById(reservationId);
         return  true;
    }
}
