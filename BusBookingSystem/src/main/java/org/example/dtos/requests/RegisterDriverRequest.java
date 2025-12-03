package org.example.dtos.requests;

import lombok.Data;

@Data
public class RegisterDriverRequest {

    private String driverName;
    private String driverContact;
    private String licenseNumber;
    private String driverEmail;


}
