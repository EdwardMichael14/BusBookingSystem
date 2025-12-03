package org.example.exceptions;

public class TravellerAlreadyRegistered extends RuntimeException    {
    public TravellerAlreadyRegistered(String message) {
        super("Traveller Already Registered");
    }
}
