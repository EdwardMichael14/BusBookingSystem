package org.example.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.Year;

@Data
public class Bus {
    private String id;
    private String BusName;
    private String plateNumber;
    private String chasisNumber;
    private String model;
    private Year year;
    private String color;
    private int NumberOfSeats = 20;
    private BusStatus status;
    private Destination destination;
    private SeatStatus seatStatus;
}

