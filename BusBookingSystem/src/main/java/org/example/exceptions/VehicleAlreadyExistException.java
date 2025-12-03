package org.example.exceptions;

public class VehicleAlreadyExistException extends RuntimeException {
    public VehicleAlreadyExistException(String message) {
        super("Vehicle already exist");
    }

}
