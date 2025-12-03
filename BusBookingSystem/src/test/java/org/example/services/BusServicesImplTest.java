package org.example.services;

import org.example.data.models.Bus;
import org.example.data.repositories.BusRepository;
import org.example.exceptions.VehicleAlreadyExistException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BusServicesImplTest {

    @Autowired
    private BusRepository busRepository;

    @AfterEach
    void tearDown() {
        busRepository.deleteAll();
    }

    @Test
    void registerBus() {
        Bus bus =  new Bus();
        Bus bus1 = new Bus();
        busRepository.save(bus1);
        busRepository.save(bus);
        assertEquals(2, busRepository.findAll().size());

    }

//    @Test
//    void testThatSameBuseIsNotSavedTwice() {
//        Bus bus1 = new Bus();
//        bus1.setChasisNumber("1234");
//        busRepository.save(bus1);
//        busRepository.save(bus1);
//
//        assertThrows(VehicleAlreadyExistException.class, () -> busRepository.save(bus1));
//    }
//

}