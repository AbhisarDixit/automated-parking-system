package com.parking.parkingspotservice.repository;

import com.parking.parkingspotservice.model.RegularSpot;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ParkSpotRepository extends MongoRepository<RegularSpot,String> {

}
