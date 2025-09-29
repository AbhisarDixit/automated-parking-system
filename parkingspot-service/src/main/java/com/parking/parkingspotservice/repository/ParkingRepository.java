package com.parking.parkingspotservice.repository;

import com.parking.parkingspotservice.model.ParkingTicket;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParkingRepository extends MongoRepository<ParkingTicket,String> {

}
