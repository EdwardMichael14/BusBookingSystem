package org.example.controllers;

import org.example.data.models.Traveller;
import org.example.dtos.requests.RegisterTravellerRequest;
import org.example.dtos.responses.RegisterTravellerResponse;
import org.example.services.TravellerServices;
import org.example.services.TravellerServicesImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("traveller/")
public class TravellerServicesController {

    private TravellerServices travellerServices = new TravellerServicesImpl();

    @PostMapping("registerTraveller")
    public ResponseEntity<RegisterTravellerResponse> registerTraveller(@RequestBody RegisterTravellerRequest request) {
        RegisterTravellerResponse registerTravellerResponse = travellerServices.registerTraveller(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(registerTravellerResponse);


    }
}
