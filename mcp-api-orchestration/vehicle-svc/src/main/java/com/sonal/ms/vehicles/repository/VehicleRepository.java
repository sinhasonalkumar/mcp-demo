package com.sonal.ms.vehicles.repository;

import com.sonal.ms.vehicles.bo.VehicleBO;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleRepository extends JpaRepository<VehicleBO, Long> {

    List<VehicleBO> findByAirportCode(String airportCode);
}
