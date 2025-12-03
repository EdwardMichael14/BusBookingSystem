package org.example.services;

import org.example.data.models.Bus;
import org.example.data.models.Driver;
import org.example.data.models.Traveller;
import org.example.data.repositories.BusRepository;
import org.example.data.repositories.DriverRepository;
import org.example.data.repositories.TravellerRepository;
import org.example.dtos.requests.RegisterBusRequest;
import org.example.dtos.requests.RegisterDriverRequest;
import org.example.dtos.requests.RegisterTravellerRequest;
import org.example.dtos.responses.RegisterBusResponse;
import org.example.dtos.responses.RegisterDriverResponse;
import org.example.dtos.responses.RegisterTravellerResponse;
import org.example.exceptions.VehicleAlreadyExistException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static org.example.utils.Mapper.*;

@Service
public class AdminServicesImpl implements AdminServices{
    @Autowired
    TravellerRepository travellerRepository;
    @Autowired
    DriverRepository driverRepository;
    @Autowired
    BusRepository busRepository;

    @Override
    public RegisterDriverResponse registerDriver(RegisterDriverRequest request) {


        Driver driver = mapRegisterDriver(request);
        driverRepository.save(driver);

       return  mapRegisterDriverResponse(driver);
    }

    @Override
    public RegisterBusResponse registerBus(RegisterBusRequest request) {
            if(busRepository.findByChasisNumber(request.getChasisNumber()).isPresent()) {
                throw new VehicleAlreadyExistException("Vehicle already exist");
            }
            Bus bus = mapRegisterBus(request);
            busRepository.save(bus);

            return mapBusResponse(bus);
    }

    @Override
    public RegisterTravellerResponse registerTraveller(RegisterTravellerRequest registerTravellerRequest) {

        Traveller traveller = mapRegisterTraveller(registerTravellerRequest);
        travellerRepository.save(traveller);

        return mapRegisterTravellerResponse(traveller);
    }
}
