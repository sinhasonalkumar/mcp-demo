package com.sonal.ms.vehicles.service;

import com.sonal.ms.vehicles.bo.VehicleBO;
import com.sonal.ms.vehicles.repository.VehicleRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class VehicleService {

    private VehicleRepository vehicleRepository;

    public List<VehicleBO> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public List<VehicleBO> getVehiclesByAirport(String airportCode){
        return  vehicleRepository.findByAirportCode(airportCode);
    }

    public VehicleBO createVehicle(VehicleBO vehicleBO){
        return vehicleRepository.save(vehicleBO);
    }

    public VehicleBO updateVehicle(Long locationId, VehicleBO vehicleBO){
        vehicleBO.setId(locationId);
        return vehicleRepository.save(vehicleBO);
    }

    public Boolean deleteVehicle(Long locationId) {
         vehicleRepository.deleteById(locationId);
         return  true;
    }
}
