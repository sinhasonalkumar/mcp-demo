package com.sonal.ms.vehicles.controller;

import com.sonal.ms.vehicles.bo.VehicleBO;
import com.sonal.ms.vehicles.service.VehicleService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/vehicles")
public class VehiclesController {

    private VehicleService vehicleService;

    @GetMapping
    public ResponseEntity<List<VehicleBO>> vehicles(){
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    @GetMapping("/{airportCode}")
    public ResponseEntity<List<VehicleBO>> vehicles(@PathVariable String airportCode){
        return ResponseEntity.ok(vehicleService.getVehiclesByAirport(airportCode));
    }

    @PostMapping
    public ResponseEntity<VehicleBO> vehicles(@RequestBody VehicleBO vehicleBO){
        return ResponseEntity.ok(vehicleService.createVehicle(vehicleBO));
    }

    @PutMapping("/{vehicleId}")
    public ResponseEntity<VehicleBO> vehicles(@PathVariable Long vehicleId, @RequestBody VehicleBO vehicleBO){
        return ResponseEntity.ok(vehicleService.updateVehicle(vehicleId, vehicleBO));
    }

    @DeleteMapping("/{vehicleId}")
    public ResponseEntity<Boolean> vehicles(@PathVariable Long vehicleId){
        return ResponseEntity.ok(vehicleService.deleteVehicle(vehicleId));
    }
}
