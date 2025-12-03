package org.example.dtos.requests;


import lombok.Data;
import org.example.data.models.Bus;
import org.example.data.models.Destination;
import org.example.data.models.Traveller;

import java.time.LocalDateTime;

@Data
public class BookTicketRequest {
    private Traveller traveller;
    private boolean hasPaid;
    private int seatNumber;
}
