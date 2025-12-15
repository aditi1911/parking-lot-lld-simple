package service;

import model.*;
import strategy.SpotAssignmentStrategy;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ParkingLot {
    private final List<ParkingFloor> floors;
    private SpotAssignmentStrategy spotAssignmentStrategy;
    private final Map<String, Ticket> activeTickets = new HashMap<>();

    public ParkingLot(List<ParkingFloor> floors, SpotAssignmentStrategy spotAssignmentStrategy){
        this.floors = floors;
        this.spotAssignmentStrategy = spotAssignmentStrategy;
    }

    public Ticket parkVehicle(Vehicle vehicle){
        ParkingSpot spot =  spotAssignmentStrategy.findSpot(floors,vehicle);
        if(spot == null){
            throw new RuntimeException("No spots available");
        }
        spot.park(vehicle);
        String ticketId = UUID.randomUUID().toString();
        Ticket ticket = new Ticket(ticketId,vehicle,spot);
        activeTickets.put(ticketId,ticket);
        return ticket;
    }

    public Reciept unparkVehicle(String ticketId){
        Ticket ticket = activeTickets.remove(ticketId);

        if(ticket == null){
            throw new RuntimeException("Invalid ticket");
        }

        ParkingSpot spot = ticket.getParkingSpot();
        spot.unpark();

        double amount = calculateAmount(ticket.getEntryTime());
        return new Reciept(ticketId,amount);

    }

    private double calculateAmount(LocalDateTime entryTime){
        return 50.0;
    }
}
