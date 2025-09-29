package com.parking.parkingspotservice.interfaces;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.parking.parkingspotservice.model.Car;
import com.parking.parkingspotservice.model.VehicleSize;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type", // JSON must include this
        visible = true     // Makes 'type' available to the implementation
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = Car.class, name = "Car"),
        // Add more vehicle types as needed
})
public interface Vehicle {
   VehicleSize vehicleSize();
   String vehicleNum();
}
