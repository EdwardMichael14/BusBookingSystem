package org.example.services;

import org.example.dtos.requests.BookTicketRequest;
import org.example.dtos.responses.BookTicketResponse;

public interface TicketServices {

    BookTicketResponse bookTicket(BookTicketRequest request);
}