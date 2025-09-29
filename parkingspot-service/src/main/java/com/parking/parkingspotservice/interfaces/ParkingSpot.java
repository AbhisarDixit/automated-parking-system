package com.parking.parkingspotservice.interfaces;

import com.parking.parkingspotservice.model.VehicleSize;

public interface ParkingSpot {
    boolean isSpotAvailable();
    void grabParkSpot(Vehicle vehicle);
    void releaseParkSpot();
    Integer getSpotNumber();
    VehicleSize getSpotSize();
}
