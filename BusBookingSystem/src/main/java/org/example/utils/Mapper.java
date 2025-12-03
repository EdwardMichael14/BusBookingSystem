package org.example.utils;

import org.example.data.models.Bus;
import org.example.data.models.Driver;
import org.example.data.models.Ticket;
import org.example.data.models.Traveller;
import org.example.dtos.requests.BookTicketRequest;
import org.example.dtos.requests.RegisterBusRequest;
import org.example.dtos.requests.RegisterDriverRequest;
import org.example.dtos.requests.RegisterTravellerRequest;
import org.example.dtos.responses.BookTicketResponse;
import org.example.dtos.responses.RegisterBusResponse;
import org.example.dtos.responses.RegisterDriverResponse;
import org.example.dtos.responses.RegisterTravellerResponse;

public class Mapper {

    public static Driver mapRegisterDriver(RegisterDriverRequest request){

        Driver driver = new Driver();

        driver.setDriverName(request.getDriverName());
        driver.setDriverContact(request.getDriverContact());
        driver.setLicenseNumber(request.getLicenseNumber());
        driver.setDriverEmail(request.getDriverEmail());

        return driver;
    }

    public static RegisterDriverResponse mapRegisterDriverResponse(Driver driver){

        RegisterDriverResponse registerDriverResponse = new RegisterDriverResponse();

        registerDriverResponse.setDriverName(driver.getDriverName());
        registerDriverResponse.setDriverEmail(driver.getDriverEmail());
        registerDriverResponse.setDriverContact(driver.getDriverContact());
        registerDriverResponse.setLicenseNumber(driver.getLicenseNumber());

        return registerDriverResponse;
    }

    public static Traveller mapRegisterTraveller(RegisterTravellerRequest request){
        Traveller traveller = new Traveller();
        traveller.setName(request.getTravellerName());
        traveller.setEmail(request.getTravellerEmail());
        traveller.setContact(request.getContact());

        return traveller;
    }

    public static RegisterTravellerResponse mapRegisterTravellerResponse(Traveller traveller){

        RegisterTravellerResponse registerTravellerResponse = new RegisterTravellerResponse();

        registerTravellerResponse.setId(traveller.getTravellerID());
        registerTravellerResponse.setTravellerName(traveller.getName());
        registerTravellerResponse.setTravellerEmail(traveller.getEmail());
        registerTravellerResponse.setContact(traveller.getContact());

        return registerTravellerResponse;
    }

    public static Bus mapRegisterBus(RegisterBusRequest request){
        Bus bus = new Bus();
        bus.setBusName(request.getBusName());
        bus.setChasisNumber(request.getChasisNumber());
        bus.setYear(request.getYear());
        bus.setModel(request.getModel());
        bus.setColor(request.getColor());
        bus.setPlateNumber(request.getPlateNumber());

        return bus;
    }

    public static RegisterBusResponse mapBusResponse(Bus bus) {

        RegisterBusResponse registerBusResponse = new RegisterBusResponse();

        registerBusResponse.setId(bus.getId());
        registerBusResponse.setBusName(bus.getBusName());
        registerBusResponse.setYear(bus.getYear());
        registerBusResponse.setModel(bus.getModel());
        registerBusResponse.setColor(bus.getColor());
        registerBusResponse.setNumberOfSeats(bus.getNumberOfSeats());

        return registerBusResponse;
    }

}


//    public static Bus map(RegisterBusRequest registerBusRequest) {
//        Bus bus = new Bus();
//
//        bus.setBusName(registerBusRequest.getBusName());
//        bus.setChasisNumber(registerBusRequest.getChasisNumber());
//        bus.setColor(registerBusRequest.getColor());
//        bus.setModel(registerBusRequest.getModel());
//        bus.setYear(registerBusRequest.getYear());
//
//        return bus;
//    }
//
//    public static RegisterBusResponse mapBusResponse(Bus bus) {
//        RegisterBusResponse registerBusResponse = new RegisterBusResponse();
//
//        registerBusResponse.setBusName(bus.getBusName());
//        registerBusResponse.setColor(bus.getColor());
//        registerBusResponse.setModel(bus.getModel());
//        registerBusResponse.setYear(bus.getYear());
//
//        return registerBusResponse;
//    }
//
//    public static Ticket mapTicketRequest(BookTicketRequest request) {
//        Ticket ticket = new Ticket();
//
//        ticket.setTravellerName(request.getTravellerName());
//        ticket.setContact(request.getContact());
//        ticket.setDestination(request.getDestination());
//        ticket.setDestinationFee(request.getDestination().price);
//        ticket.setContact(request.getContact());
//
//
//        return ticket;
//
//    }
//
//    public static BookTicketResponse mapBookTicketResponse(Ticket ticket) {
//        BookTicketResponse bookTicketResponse = new BookTicketResponse();
//
//        bookTicketResponse.getTicketId();
//        bookTicketResponse.setContact(ticket.getContact());
//        bookTicketResponse.setDestination(ticket.getDestination());
//        bookTicketResponse.setPrice(ticket.getDestinationFee());
//        bookTicketResponse.setBookingDate(ticket.getDateOfBooking());
//        bookTicketResponse.setPaymentTime(ticket.getDateOfPayment());
//
//        return bookTicketResponse;
//    }
//
//    public static Traveller mapTraveller(RegisterTravellerRequest registerTravellerRequest) {
//
//        Traveller traveller = new Traveller();
//
//        traveller.setName(registerTravellerRequest.getTravellerName());
//        traveller.setContact(registerTravellerRequest.getContact());
//        traveller.setDestination(registerTravellerRequest.getDestination());
//        traveller.setEmail(registerTravellerRequest.getTravellerEmail());
//
//        return traveller;
//    }
//
//    public static RegisterTravellerResponse mapTravellerResponse(Traveller traveller) {
//
//        RegisterTravellerResponse registerTravellerResponse = new RegisterTravellerResponse();
//
//        registerTravellerResponse.setTravellerName(traveller.getName());
//        registerTravellerResponse.setTravellerEmail(traveller.getEmail());
//        registerTravellerResponse.setContact(traveller.getContact());
//        registerTravellerResponse.setDestination(traveller.getDestination());
//
//        return  registerTravellerResponse;
//
//    }

