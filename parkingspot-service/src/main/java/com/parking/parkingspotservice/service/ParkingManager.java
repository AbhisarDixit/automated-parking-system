package com.parking.parkingspotservice.service;

import com.parking.parkingspotservice.interfaces.ParkingSpot;
import com.parking.parkingspotservice.interfaces.Vehicle;
import com.parking.parkingspotservice.model.RegularSpot;
import com.parking.parkingspotservice.model.VehicleSize;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ParkingManager {
    private final Map<VehicleSize, List<ParkingSpot>> availableSpots;
    private final Map<Vehicle, ParkingSpot> vehicleToSpotMap;

    // Create Parking Manager based on a given map of available spots
    public ParkingManager(Map<VehicleSize, List<ParkingSpot>> availableSpots) {
        this.availableSpots = availableSpots;
        this.vehicleToSpotMap = new HashMap<>();
    }

    public ParkingManager() {
        this.availableSpots = new HashMap<>();
        this.vehicleToSpotMap = new HashMap<>();

        availableSpots.put(VehicleSize.MEDIUM,new ArrayList<>(Arrays.asList(
                new RegularSpot(1),
                new RegularSpot(2)
        )));
    }



    public ParkingSpot findSpotForVehicle(Vehicle vehicle) {
        VehicleSize vehicleSize = vehicle.vehicleSize();

        // Start looking for the smallest spot that can fit the vehicle
        for (VehicleSize size : VehicleSize.values()) {
            if (size.ordinal() >= vehicleSize.ordinal()) {
                List<ParkingSpot> spots = availableSpots.get(size);
                for (ParkingSpot spot : spots) {
                    if (spot.isSpotAvailable()) {
                        return spot; // Return the first available spot
                    }
                }
            }
        }
        return null; // No suitable spot found
    }

    public ParkingSpot parkVehicle(Vehicle vehicle) {
        ParkingSpot spot = findSpotForVehicle(vehicle);
        if (spot != null) {
            spot.grabParkSpot(vehicle);
            vehicleToSpotMap.put(vehicle, spot); // Record the parking spot for the vehicle
            availableSpots.get(spot.getSpotSize()).remove(spot);// Remove the spot from the available list
            return spot; // Parking successful
        }
        return null; // No spot found for this vehicle
    }

    public void unparkVehicle(Vehicle vehicle) {
        ParkingSpot spot = vehicleToSpotMap.remove(vehicle);
        if (spot != null) {
            spot.releaseParkSpot();
            availableSpots.get(spot.getSpotSize()).add(spot);
        }
    }
}
