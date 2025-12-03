package org.example.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class Driver {

    private String driverName;
    private String driverContact;
    private String driverEmail;
    @Id
    private String driverId;
    private String licenseNumber;
    private String aasignedBusId;
}
