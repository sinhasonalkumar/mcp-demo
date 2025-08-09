package com.sonal.ai.mcp_demo.client;

import com.sonal.ai.mcp_demo.vo.Location;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@AllArgsConstructor
@Service
public class LocationServiceClient {

    private RestTemplate restTemplate;

    public List<Location> getAllLocations(){
        return restTemplate.getForObject("http://localhost:8081/locations",  List.class);
    }

    public Location getLocationByAirport(String airportCode){
        return  restTemplate.getForObject("http://localhost:8081/locations/" + airportCode,  Location.class);
    }

    public Location createLocation(String city, String airportCode){
        Location location = new Location();
        location.setCity(city);
        location.setAirportCode(airportCode);
        return restTemplate.postForObject("http://localhost:8081/locations", location,   Location.class);
    }

    public Location updateLocation(Long locationId, String city, String airportCode){
        Location location = new Location();
        location.setCity(city);
        location.setAirportCode(airportCode);

        restTemplate.put("http://localhost:8081/locations/" + locationId, location);

        location.setId(locationId);
        return location;
    }

    public String deleteLocation(Long locationId) {
        restTemplate.delete("http://localhost:8081/locations/" + locationId);
        return "Location Id=" + locationId + " deleted";

    }

}
