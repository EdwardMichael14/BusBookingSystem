package org.example.services;

import org.example.dtos.requests.RegisterBusRequest;
import org.example.dtos.requests.RegisterDriverRequest;
import org.example.dtos.responses.RegisterBusResponse;
import org.example.dtos.responses.RegisterDriverResponse;

public interface AdminServices extends TravellerServices{

    RegisterDriverResponse registerDriver(RegisterDriverRequest request);

    RegisterBusResponse registerBus(RegisterBusRequest request);
}
