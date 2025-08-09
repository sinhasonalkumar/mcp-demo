package com.sonal.ai.mcp_demo.repository;

import com.sonal.ai.mcp_demo.vo.Location;
import com.sonal.ai.mcp_demo.vo.Vehicle;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class Repository {


    public  Map<String, Location> allCarRentLocations() {
        return LOCATIONS;
    }

    public  Map<String, List<Vehicle>> vehicleInventory() {
        return INVENTORY;
    }





    private static final Map<String, Location> LOCATIONS = initLocations();

    private static final Map<String, List<Vehicle>> INVENTORY = initVehicleInventory();

    private static Map<String, Location> initLocations(){
        Map<String, Location> locations = new HashMap<>();

        Location Location1 = new Location("Denver", "DEN");
        Location Location2 = new Location("Los Angeles", "LAX");
        Location Location3 = new Location("San Francisco", "SFO");
        Location Location4 = new Location("Chicago", "ORD");

        locations.put(Location1.getAirportCode(), Location1);
        locations.put(Location2.getAirportCode(), Location2);
        locations.put(Location3.getAirportCode(), Location3);
        locations.put(Location4.getAirportCode(), Location4);

        return locations;
    }

    private static Map<String, List<Vehicle>> initVehicleInventory(){
        Map<String, List<Vehicle>> vehicleInventory = new HashMap<>();

        Vehicle Vehicle1 = new Vehicle("Ddoge", "Challenger-SRT");
        Vehicle Vehicle2 = new Vehicle("Ford", "Mustang-GT");

        List<Vehicle> LAVehicles = new ArrayList<>();
        LAVehicles.add(Vehicle1);
        LAVehicles.add(Vehicle2);
        vehicleInventory.put("LAX", LAVehicles);

        Vehicle Vehicle3 = new Vehicle("Lexus", "Lexus-RX");
        Vehicle Vehicle4 = new Vehicle("Toyota", "Highlander");

        List<Vehicle> denverVehicles = new ArrayList<>();
        denverVehicles.add(Vehicle3);
        denverVehicles.add(Vehicle4);
        vehicleInventory.put("DEN", denverVehicles);


        Vehicle Vehicle5 = new Vehicle("Honda", "Accord");
        Vehicle Vehicle6 = new Vehicle("Toyota", "Highlander");

        List<Vehicle> sfVehicles = new ArrayList<>();
        sfVehicles.add(Vehicle5);
        sfVehicles.add(Vehicle6);

        vehicleInventory.put("SFO", sfVehicles);


        Vehicle Vehicle7 = new Vehicle("Lexus", "Lexus-RX");
        Vehicle Vehicle8 = new Vehicle("Subaru", "Legacy");
        Vehicle Vehicle9 = new Vehicle("Ddoge", "Challenger-SRT");

        List<Vehicle> chicagoVehicles = new ArrayList<>();
        chicagoVehicles.add(Vehicle7);
        chicagoVehicles.add(Vehicle8);
        chicagoVehicles.add(Vehicle9);

        vehicleInventory.put("ORD", chicagoVehicles);

        return vehicleInventory;
    }




}
