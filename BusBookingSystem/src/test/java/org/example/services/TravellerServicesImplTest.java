package org.example.services;

import org.example.data.models.Traveller;
import org.example.data.repositories.TravellerRepository;
import org.example.exceptions.TravellerAlreadyRegistered;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TravellerServicesImplTest {
    @Autowired
    TravellerRepository travellerRepository;
    private Traveller traveller;

    @BeforeEach
    void setUp() {
        traveller = new Traveller();
        travellerRepository.deleteAll();
    }



    @Test
    void registerTraveller() {

        travellerRepository.save(traveller);
        assertEquals(1, travellerRepository.findAll().size());
    }

//    @Test
//    void TravellerAlreadyExists() {
//        Traveller traveller2 = new Traveller();
//        traveller2.setEmail("Eng.Kogi@gmail.com");
//        travellerRepository.save(traveller2);
//        travellerRepository.save(traveller2);
//        assertThrows(TravellerAlreadyRegistered.class, () -> travellerRepository.save(traveller));
//    }
}