package com.parking.parkingspotservice.dto;

import com.parking.parkingspotservice.interfaces.ParkingSpot;
import com.parking.parkingspotservice.model.ParkingTicket;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ParkingResponse {
    String message;
    String ticketId;
    ParkingSpot parkingSpot;
    LocalDateTime entryTime;
    LocalDateTime exitTime;



}

