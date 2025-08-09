package com.sonal.ms.locations.repository;

import com.sonal.ms.locations.bo.LocationBO;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LocationRepository extends JpaRepository<LocationBO, Long> {

    List<LocationBO> findByAirportCode(String airportCode);
}
