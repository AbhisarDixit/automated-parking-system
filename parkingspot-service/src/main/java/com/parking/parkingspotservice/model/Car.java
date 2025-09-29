package com.parking.parkingspotservice.model;

import com.parking.parkingspotservice.interfaces.Vehicle;
import lombok.Data;

@Data
public class Car implements Vehicle {
    String vehicleNum;
    String type;

    public Car() {
        // required by Jackson
    }

    public Car(String vehicleNumber)
    {
        this.vehicleNum = vehicleNumber;
//        this.type = "Car";
    }

    @Override
    public VehicleSize vehicleSize() {
        return VehicleSize.MEDIUM;
    }

    @Override
    public String vehicleNum() {
        return this.vehicleNum;
    }
}
