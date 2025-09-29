package com.parking.parkingspotservice.model;

import com.parking.parkingspotservice.interfaces.ParkingSpot;
import com.parking.parkingspotservice.interfaces.Vehicle;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Document
public class ParkingTicket {
    //Make it as mongo db id
    @Id
    String ticketId;
    final Vehicle vehicle;           // The vehicle associated with the ticket
    final ParkingSpot parkingSpot;  // The parking spot where the vehicle is parked
    final LocalDateTime entryTime;
    LocalDateTime exitTime;

    public ParkingTicket(
            Vehicle vehicle, ParkingSpot parkingSpot, LocalDateTime entryTime) {
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = entryTime;
        this.exitTime = null;
        // Initially, exitTime is null because the vehicle is still parked
    }

    public BigDecimal calculateParkingDuration() {
        //Dummy value for now
        return new BigDecimal("10.50");
    }

}
