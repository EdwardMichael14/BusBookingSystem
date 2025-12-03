package org.example.services;

import org.example.dtos.requests.RegisterTravellerRequest;
import org.example.dtos.responses.RegisterTravellerResponse;
import org.springframework.stereotype.Service;

@Service
public interface TravellerServices {

    RegisterTravellerResponse registerTraveller(RegisterTravellerRequest registerTravellerRequest);
}
