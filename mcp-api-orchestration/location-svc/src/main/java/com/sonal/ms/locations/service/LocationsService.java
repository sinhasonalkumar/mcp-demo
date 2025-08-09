package com.sonal.ms.locations.service;

import com.sonal.ms.locations.bo.LocationBO;
import com.sonal.ms.locations.repository.LocationRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class LocationsService {

    private LocationRepository locationRepository;

    public List<LocationBO> getAllLocations() {
        return locationRepository.findAll();
    }

    public List<LocationBO> getLocationsByAirport(String airportCode){
        return  locationRepository.findByAirportCode(airportCode);
    }

    public LocationBO createLocation(LocationBO locationBO){
        return locationRepository.save(locationBO);
    }

    public LocationBO updateLocation(Long locationId, LocationBO locationBO){
        locationBO.setId(locationId);
        return locationRepository.save(locationBO);
    }

    public Boolean deleteLocation(Long locationId) {
         locationRepository.deleteById(locationId);
         return  true;
    }
}
