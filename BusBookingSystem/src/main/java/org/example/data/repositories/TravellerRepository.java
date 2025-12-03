package org.example.data.repositories;

import org.example.data.models.Traveller;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TravellerRepository extends MongoRepository<Traveller,String> {

   Optional <String> findByEmail(String travellerEmail);
}
