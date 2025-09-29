package com.parking.parkingspotservice.service;

import com.parking.parkingspotservice.dto.ParkingResponse;
import com.parking.parkingspotservice.interfaces.ParkingSpot;
import com.parking.parkingspotservice.interfaces.Vehicle;
import com.parking.parkingspotservice.model.ParkingTicket;
import com.parking.parkingspotservice.repository.ParkingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ParkingLot {
    // Manages parking spots and vehicle assignments
    private final ParkingManager parkingManager;
    private final ParkingRepository parkingRepository;



    public ParkingLot(ParkingManager parkingManager, ParkingRepository parkingRepository) {
        this.parkingManager = parkingManager;
        this.parkingRepository = parkingRepository;
    }

    // Method to handle vehicle entry into the parking lot
    public ParkingResponse handleVehicleEntry(Vehicle vehicle) {
        ParkingResponse parkingResponse = new ParkingResponse();
        // Delegate parking logic to ParkingManager
        ParkingSpot spot = parkingManager.parkVehicle(vehicle);

        if (spot != null) {
            // Create ticket with entry time
            ParkingTicket ticket = new ParkingTicket(vehicle, spot, LocalDateTime.now());
             ParkingTicket savedTicket = parkingRepository.save(ticket);

             // *** Convert this to mapperUtil later

             parkingResponse.setParkingSpot(savedTicket.getParkingSpot());
             parkingResponse.setEntryTime(savedTicket.getEntryTime());
             parkingResponse.setTicketId(savedTicket.getTicketId());
             parkingResponse.setExitTime(savedTicket.getExitTime());
            return parkingResponse;
        }
        return parkingResponse;
        // Add exception or any other message stating slot is occupied
    }

    // Method to handle vehicle exit from the parking lot
    public ParkingResponse handleVehicleExit(String ticketId) {
        ParkingResponse parkingResponse = new ParkingResponse();

        return parkingRepository.findById(ticketId)
                .map(ticket -> {
                    if (ticket.getExitTime() != null) {
                        parkingResponse.setMessage("vehicle Already exited");
                        return parkingResponse;
                    }
                    ticket.setExitTime(LocalDateTime.now());
                    parkingManager.unparkVehicle(ticket.getVehicle());
                    //parkingRepository.save(ticket);
                   //*** Need to separate this to mapper utility kind of class
                    parkingResponse.setParkingSpot(ticket.getParkingSpot());
                    parkingResponse.setEntryTime(ticket.getEntryTime());
                    parkingResponse.setTicketId(ticket.getTicketId());
                    parkingResponse.setExitTime(ticket.getExitTime());
                    return parkingResponse;
                })
                .orElse(parkingResponse);
    }
}
