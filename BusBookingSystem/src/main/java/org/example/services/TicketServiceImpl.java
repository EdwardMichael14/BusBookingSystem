//package org.example.services;
//
//import org.example.data.models.Ticket;
//import org.example.data.repositories.TicketRepository;
//import org.example.dtos.requests.BookTicketRequest;
//import org.example.dtos.responses.BookTicketResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import static org.example.utils.Mapper.mapBookTicketResponse;
//import static org.example.utils.Mapper.mapTicketRequest;
//
//@Service
//public class TicketServiceImpl implements TicketServices {
//    @Autowired
//    private TicketRepository ticketRepository;
//
//    @Override
//    public BookTicketResponse bookTicket(BookTicketRequest request) {
//
//        Ticket ticket = mapTicketRequest(request);
//
//        Ticket tickets = ticketRepository.save(ticket);
//
//    return mapBookTicketResponse(tickets);
//
//    }
//}
