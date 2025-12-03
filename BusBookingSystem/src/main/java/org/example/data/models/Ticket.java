package org.example.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Data
public class Ticket {
    @Id
    private String ticketId;
    private Traveller traveller;
    private Bus bus;
    private boolean hasPaid;
    private int seatNumber;
    private LocalDateTime dateOfBooking =  LocalDateTime.now();
    private LocalDateTime dateOfPayment = LocalDateTime.now();
    private double destinationFee;

}
