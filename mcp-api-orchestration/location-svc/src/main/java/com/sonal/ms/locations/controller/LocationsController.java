package com.sonal.ms.locations.controller;

import com.sonal.ms.locations.bo.LocationBO;
import com.sonal.ms.locations.service.LocationsService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/locations")
public class LocationsController {

    private LocationsService locationsService;

    @GetMapping
    public ResponseEntity<List<LocationBO>> locations(){
        return ResponseEntity.ok(locationsService.getAllLocations());
    }

    @GetMapping("/{airportCode}")
    public ResponseEntity<List<LocationBO>> locations(@PathVariable String airportCode){
        return ResponseEntity.ok(locationsService.getLocationsByAirport(airportCode));
    }

    @PostMapping
    public ResponseEntity<LocationBO> locations(@RequestBody  LocationBO locationBO){
        return ResponseEntity.ok(locationsService.createLocation(locationBO));
    }

    @PutMapping("/{locationId}")
    public ResponseEntity<LocationBO> locations(@PathVariable Long locationId, @RequestBody  LocationBO locationBO){
        return ResponseEntity.ok(locationsService.updateLocation(locationId, locationBO));
    }

    @DeleteMapping("/{locationId}")
    public ResponseEntity<Boolean> locations(@PathVariable Long locationId){
        return ResponseEntity.ok(locationsService.deleteLocation(locationId));
    }
}
