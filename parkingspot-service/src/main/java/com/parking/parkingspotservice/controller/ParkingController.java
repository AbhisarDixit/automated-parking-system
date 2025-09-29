package com.parking.parkingspotservice.controller;

import com.parking.parkingspotservice.dto.ParkingResponse;
import com.parking.parkingspotservice.interfaces.Vehicle;
import com.parking.parkingspotservice.service.ParkingLot;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/parking")
@RequiredArgsConstructor
public class ParkingController {

    private final ParkingLot parkingLot;

    @GetMapping("/vehicleEntry")
    public ParkingResponse vehicleEntry(@RequestBody Vehicle vehicle)
    {
       return parkingLot.handleVehicleEntry(vehicle);
    }
    @GetMapping("/vehicleExit/{ticketId}")
    public ParkingResponse vehicleExit(@PathVariable String ticketId)
    {

       return parkingLot.handleVehicleExit(ticketId);
    }


}
