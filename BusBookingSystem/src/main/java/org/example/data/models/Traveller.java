package org.example.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document
public class Traveller {
    @Id
    private String travellerID;
    private String name;
    private String destination;
    private String contact;
    private String email;
    private LocalDateTime registrationDate;

}
