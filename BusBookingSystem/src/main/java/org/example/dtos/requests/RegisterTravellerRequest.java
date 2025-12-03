package org.example.dtos.requests;

import lombok.Data;

@Data
public class RegisterTravellerRequest {

    private String travellerName;
    private String travellerEmail;
    private String contact;
    private String destination;
}
