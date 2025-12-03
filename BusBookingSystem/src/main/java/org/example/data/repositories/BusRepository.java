package org.example.data.repositories;

import org.example.data.models.Bus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BusRepository extends MongoRepository<Bus,String> {

   Optional <Bus> findByChasisNumber(String chasisNumber);
}
