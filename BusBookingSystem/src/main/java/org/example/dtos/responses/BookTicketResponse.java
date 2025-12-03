package org.example.dtos.responses;


import lombok.Data;
import org.example.data.models.Destination;

import java.time.LocalDateTime;

@Data
public class BookTicketResponse {
    private String travellerName;
    private Destination destination;
    private String contact;
    private String ticketId;
    private boolean hasPaid;
    private double price;
    private LocalDateTime bookingDate;
    private LocalDateTime paymentTime;
}
