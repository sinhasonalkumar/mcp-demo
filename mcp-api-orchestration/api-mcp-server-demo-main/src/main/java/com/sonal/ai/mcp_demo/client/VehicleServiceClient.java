package com.sonal.ai.mcp_demo.client;

import com.sonal.ai.mcp_demo.vo.Vehicle;
import com.sonal.ai.mcp_demo.vo.Vehicle;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@AllArgsConstructor
@Service
public class VehicleServiceClient {

    private RestTemplate restTemplate;

    public List<Vehicle> getAllVehicles(){
        return restTemplate.getForObject("http://localhost:8082/vehicles",  List.class);
    }

    public List<Vehicle> getVehiclesByAirport(String airportCode){
        return  restTemplate.getForObject("http://localhost:8082/vehicles/" + airportCode,  List.class);
    }

    public Vehicle createVehicle(String airportCode, String vehicleMake, String vehicleModel, String price){
        Vehicle vehicle = new Vehicle();
        vehicle.setAirportCode(airportCode);
        vehicle.setMake(vehicleMake);
        vehicle.setModel(vehicleModel);
        vehicle.setPrice(price);
        return restTemplate.postForObject("http://localhost:8082/vehicles", vehicle,   Vehicle.class);
    }

    public Vehicle updateVehicle(Long vehicleId, String airportCode, String vehicleMake, String vehicleModel, String price){
        Vehicle vehicle = new Vehicle();
        vehicle.setAirportCode(airportCode);
        vehicle.setMake(vehicleMake);
        vehicle.setModel(vehicleModel);
        vehicle.setPrice(price);
        restTemplate.put("http://localhost:8082/vehicles/" + vehicleId, vehicle);
        vehicle.setId(vehicleId);
        return vehicle;
    }

    public String deleteVehicle(Long vehicleId) {
        restTemplate.delete("http://localhost:8082/vehicles/" + vehicleId);
        return "Vehicle Id=" + vehicleId + " deleted";

    }

}
