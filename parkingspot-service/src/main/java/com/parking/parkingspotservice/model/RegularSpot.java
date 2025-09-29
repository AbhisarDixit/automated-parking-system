package com.parking.parkingspotservice.model;

import com.parking.parkingspotservice.interfaces.ParkingSpot;
import com.parking.parkingspotservice.interfaces.Vehicle;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
//@Document
public class RegularSpot implements ParkingSpot {

//    @Id
//    String parkingSpotId;
    Vehicle vehicle;   // The vehicle currently occupying the spot
    Integer spotNumber;

    public RegularSpot(Integer spotNumber)
    {
        this.spotNumber = spotNumber;
    }


    @Override
    public Integer getSpotNumber() {
        return spotNumber;
    }

    @Override
    public boolean isSpotAvailable() {
        return vehicle == null;
    }
    @Override
    public void grabParkSpot(Vehicle vehicle) {
        if (isSpotAvailable()) {
            this.vehicle = vehicle;
        }
    }

    @Override
    public void releaseParkSpot() {
        this.vehicle = null;
    }
    @Override
    public VehicleSize getSpotSize() {
        return VehicleSize.MEDIUM;
    }
}
