package com.sonal.ai.mcp_demo.services;

import com.sonal.ai.mcp_demo.client.LocationServiceClient;
import com.sonal.ai.mcp_demo.client.ReservationServiceClient;
import com.sonal.ai.mcp_demo.client.VehicleServiceClient;
import com.sonal.ai.mcp_demo.vo.Location;
import com.sonal.ai.mcp_demo.vo.Reservation;
import com.sonal.ai.mcp_demo.vo.Vehicle;
import lombok.AllArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.*;

@AllArgsConstructor
@Service
public class BookingService {

    private LocationServiceClient locationServiceClient;
    private VehicleServiceClient vehicleServiceClient;
    private ReservationServiceClient reservationServiceClient;

    @Tool(name = "getAllCarRentLocations",
            description = "Get all the Fox car/vehicle rental locations from where customers can book/rent car/vehicle reservation. This returns all Fox rental locations with its cityName and AirportCode")
    public List<Location> getAllCarRentLocations() {
        return locationServiceClient.getAllLocations();
    }

    @Tool(name = "findCarRentLocationByAirPortCode",
            description = "Get the Fox car/vehicle rental location by airportCode from where customers can book/rent car/vehicle reservation. This returns Fox rental locations with its cityName and AirportCode")
    public Location findCarRentLocationByAirPortCode(String airportCode) {
        return locationServiceClient.getLocationByAirport(airportCode);
    }

    @Tool(name = "createFoxRentalLocation",
            description = "Creates new Fox rental location to rent a car. This returns newly added Fox rental locations with its location id, cityName and AirportCode")
    public Location createFoxRentalLocation(String city, String airportCode) {
        return locationServiceClient.createLocation(city, airportCode);
    }

    @Tool(name = "updateExistingFoxRentalLocation",
            description = "Updates existing Fox rental location to rent a car. This returns newly added Fox rental locations with its location id, cityName and AirportCode")
    public Location updateExistingFoxRentalLocation(Long locationId, String city, String airportCode) {
        return locationServiceClient.updateLocation(locationId, city, airportCode);
    }

    @Tool(name = "removesOrDeletesExistingFoxRentalLocation",
            description = "Removes or delete existing Fox rental location to rent a car. This returns location id of the deleted or removed Fox rental location")
    public String removesExistingFoxRentalLocation(Long locationId) {
        return locationServiceClient.deleteLocation(locationId);
    }



    @Tool(name = "getAllVehicles",
            description = "Get all the Fox car/vehicle available in rental locations which can book/rent car/vehicle reservation. This returns all available vehicle/cars with its vehicle id, make, model, price and airportCode. Price is dollar per day")
    public List<Vehicle> getAllVehicles() {
        return vehicleServiceClient.getAllVehicles();
    }

    @Tool(name = "getVehicleByLocation",
            description = "Get the Fox car/vehicle available in rental locations by airportCode which can book/rent car/vehicle reservation. This returns all available vehicle/cars with its vehicle id, make and model")
    public List<Vehicle> getVehicleByLocation(String airportCode) {
        return vehicleServiceClient.getVehiclesByAirport(airportCode);
    }

    @Tool(name = "addNewVehicleToFoxFleet",
            description = "Add new vehicle to Fox fleet in given rental locations as input passed as input parameters. This returns added vehicle details with its vehicle id, make, model, price and airportCode. Price is dollar per day")
    public Vehicle addNewVehicleToFoxFleet(String airportCode, String vehicleMake, String vehicleModel, String price) {
        return vehicleServiceClient.createVehicle(airportCode, vehicleMake, vehicleModel, price);
    }

    @Tool(name = "updateExistingVehicleToFoxFleet",
            description = "Update the details  of existing car/vehicle available as Fox fleet in rental locations as input passed as input parameters. This returns updated vehicle details with its vehicle id, make, model, price and airportCode. Price is dollar per day")
    public Vehicle updateExistingVehicleToFoxFleet(Long vehicleId, String airportCode, String vehicleMake, String vehicleModel, String price) {
        return vehicleServiceClient.updateVehicle(vehicleId, airportCode, vehicleMake, vehicleModel, price);
    }

    @Tool(name = "removesOrDeleteExistingVehicleToFoxFleet",
            description = "Removes or deletes existing vehicle from Fox fleet in given rental locations as input passed as input parameters. This returns removed or deleted vehicle's id")
    public String removesOrDeleteExistingVehicleToFoxFleet(Long vehicleId) {
        return vehicleServiceClient.deleteVehicle(vehicleId);
    }




    @Tool(name = "bookReservation",
            description = "Book vehicle/car reservation based on input parameters .This returns Reservation details based on reservation object")
    public Reservation bookReservation(String airportCode, String city, Long vehicleId, String vehicleMake, String vehicleModel, String firstName, String lastName, String driverLicense, Date startData,Date endDate) {
        return reservationServiceClient.createReservation(airportCode, city, vehicleId, vehicleMake, vehicleModel, firstName, lastName, driverLicense, startData, endDate);
    }

    @Tool(name = "getAllReservations",
            description = "gets all booked reservations for all Fox locations")
    public List<Reservation> getAllReservations() {
        return reservationServiceClient.getAllReservations();
    }

    @Tool(name = "getReservationsByLocation",
            description = "gets all booked reservations in Fox location by AirportCode")
    public List<Reservation> getReservationsByLocation(String airportCode) {
        return reservationServiceClient.getReservationsByAirport(airportCode);
    }

    @Tool(name = "getReservationsByReservationId",
            description = "gets all booked reservation by reservationId")
    public Reservation getReservationByReservationId(UUID reservationId) {
        return reservationServiceClient.getReservationByReservationId(reservationId);
    }

    @Tool(name = "updateReservation",
            description = "Update booked reservation based on input parameters .This returns Reservation details based on reservation object")
    public Reservation updateReservation(UUID reservationId, String airportCode, String city, Long vehicleId, String vehicleMake, String vehicleModel, String firstName, String lastName, String driverLicense, Date startData,Date endDate) {
        return reservationServiceClient.updateReservation(reservationId, airportCode, city, vehicleId, vehicleMake, vehicleModel, firstName, lastName, driverLicense, startData, endDate);
    }

    @Tool(name = "cancelReservationsByReservationId",
            description = "cancels booked reservation by reservationId")
    public String cancelReservationsByReservationId(UUID reservationId) {
        return reservationServiceClient.cancelReservation(reservationId);
    }
}
