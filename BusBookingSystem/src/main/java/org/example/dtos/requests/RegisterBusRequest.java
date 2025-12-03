package org.example.dtos.requests;

import lombok.Data;

import java.time.Year;

@Data
public class RegisterBusRequest {

    private String BusName;
    private String chasisNumber;
    private String model;
    private Year year;
    private String color;
    private String plateNumber;

}
