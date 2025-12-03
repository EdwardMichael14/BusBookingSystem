package org.example.dtos.responses;

import lombok.Data;

@Data
public class RegisterDriverResponse {

    private String driverName;
    private String driverContact;
    private String licenseNumber;
    private String driverEmail;
}
