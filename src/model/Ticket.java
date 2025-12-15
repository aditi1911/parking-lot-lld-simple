package model;

import javax.swing.text.html.parser.Entity;
import java.time.LocalDateTime;

public class Ticket {
    String ticketId;
    LocalDateTime entryTime;
    private final Vehicle vehicle;
    private final ParkingSpot parkingSpot;

    public String getTicketId() {
        return ticketId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public Ticket(String ticketId, Vehicle vehicle, ParkingSpot parkingSpot){
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        entryTime = LocalDateTime.now();

    }


}
