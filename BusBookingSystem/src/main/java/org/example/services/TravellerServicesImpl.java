package org.example.services;

import org.example.data.models.Traveller;
import org.example.data.repositories.TravellerRepository;
import org.example.dtos.requests.RegisterTravellerRequest;
import org.example.dtos.responses.RegisterTravellerResponse;
import org.example.exceptions.TravellerAlreadyRegistered;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static org.example.utils.Mapper.*;

@Service
public class TravellerServicesImpl implements TravellerServices {

    @Autowired
    private TravellerRepository travellerRepository;

    @Override
    public RegisterTravellerResponse registerTraveller(RegisterTravellerRequest registerTravellerRequest) {

        if(travellerRepository.findByEmail(registerTravellerRequest.getTravellerEmail()).isPresent()){
            throw new TravellerAlreadyRegistered("Traveller Already Registered");
        }
        Traveller traveller = mapRegisterTraveller(registerTravellerRequest);
        travellerRepository.save(traveller);

        return mapRegisterTravellerResponse(traveller);
    }


}