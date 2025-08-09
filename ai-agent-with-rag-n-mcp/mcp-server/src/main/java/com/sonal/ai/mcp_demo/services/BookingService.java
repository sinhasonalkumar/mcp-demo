package com.sonal.ai.mcp_demo.services;

import com.sonal.ai.mcp_demo.repository.Repository;
import com.sonal.ai.mcp_demo.vo.Location;
import com.sonal.ai.mcp_demo.vo.Reservation;
import com.sonal.ai.mcp_demo.vo.Vehicle;
import lombok.AllArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BookingService {

    @Autowired
    private Repository repository;

    private List<Reservation> reservations = new ArrayList<>();

    @Tool(name = "getAllCarRentLocations",
            description = "Get all the Fox car/vehicle rental locations from where customers can book/rent car/vehicle reservation. This returns all Fox rental locations with its cityName and AirportCode")
    public Map<String, Location> getAllCarRentLocations() {
        return repository.allCarRentLocations();
    }

    @Tool(name = "findCarRentLocationByAirPortCode",
            description = "Get the Fox car/vehicle rental locations by airportCode from where customers can book/rent car/vehicle reservation. This returns Fox rental locations with its cityName and AirportCode")
    public Location findCarRentLocationByAirPortCode(String airportCode) {
        return repository.allCarRentLocations().get(airportCode);
    }


    @Tool(name = "getAllVehicles",
            description = "Get all the Fox car/vehicle available in rental locations which can book/rent car/vehicle reservation. This returns all available vehicle/cars with its make and model by airportCode")
    public Map<String, List<Vehicle>> getAllVehicles() {
        return repository.vehicleInventory();
    }



    @Tool(name = "getVehicleByLocation",
            description = "Get the Fox car/vehicle available in rental locations by airportCode which can book/rent car/vehicle reservation. This returns all available vehicle/cars with its make and model")
    public List<Vehicle> getVehicleByLocation(String airportCode) {
        return repository.vehicleInventory().get(airportCode);
    }


    @Tool(name = "bookReservation",
            description = "Book vehicle/car reservation based on input parameters .This returns Reservation details based on reservation object")
    public Reservation bookReservation(String airportCode, String make, String model, String firstName, String lastName, String driverLicense, Date startData,Date endDate) {

        Reservation reservation = new Reservation(UUID.randomUUID(), firstName, lastName, driverLicense, airportCode, startData, endDate, new Vehicle(make, model));
        reservations.add(reservation);
        return  reservation;
    }

    @Tool(name = "getAllReservations",
            description = "gets all booked reservations for all Fox locations")
    public List<Reservation> getAllReservations() {

        return  this.reservations;
    }
}
