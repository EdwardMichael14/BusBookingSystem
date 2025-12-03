package org.example.dtos.responses;

import lombok.Data;

import java.time.Year;


@Data
public class RegisterBusResponse {

    private String id;
    private String BusName;
    private String model;
    private String color;
    private Year year;
    private String plateNumber;
    private int NumberOfSeats;
}
