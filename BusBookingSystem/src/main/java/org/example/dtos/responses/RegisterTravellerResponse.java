package org.example.dtos.responses;

import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class RegisterTravellerResponse {

    private String id;
    private String travellerName;
    private String travellerEmail;
    private String contact;
    private String destination;
}
