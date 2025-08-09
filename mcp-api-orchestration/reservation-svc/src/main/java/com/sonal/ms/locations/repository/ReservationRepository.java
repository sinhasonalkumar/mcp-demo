package com.sonal.ms.locations.repository;

import com.sonal.ms.locations.bo.ReservationBO;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ReservationRepository extends JpaRepository<ReservationBO, UUID> {

    List<ReservationBO> findByAirportCode(String airportCode);
}
