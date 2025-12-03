package org.example.data.models;

public enum Destination {

    ONICHA(200),
    ANAMBRA(150),
    ENUGU(400),
    ABIA(150);

    public double price;

    Destination(double price) {
        this.price = price;

    }

}
