import model.*;
import service.ParkingLot;
import strategy.NearestSpotStrategy;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ParkingSpot spot1 = new ParkingSpot("S1", SpotType.SMALL);
        ParkingSpot spot2 = new ParkingSpot("M1", SpotType.MEDIUM);
        ParkingSpot spot3 = new ParkingSpot("L1", SpotType.LARGE);
        ParkingSpot spot4 = new ParkingSpot("S2", SpotType.SMALL);
        ParkingSpot spot5 = new ParkingSpot("M2", SpotType.MEDIUM);
        ParkingSpot spot6 = new ParkingSpot("L2", SpotType.LARGE);

        ParkingFloor floor1 = new ParkingFloor(1, List.of(spot1,spot2,spot3));
        ParkingFloor floor2 = new ParkingFloor(2, List.of(spot4,spot5,spot6));

        ParkingLot parkingLot = new ParkingLot(List.of(floor1,floor2), new NearestSpotStrategy());

        Vehicle vehicle = new Vehicle("UP78BQ7989", VehicleType.FOUR_WHEELER);

        Ticket ticket = parkingLot.parkVehicle(vehicle);
        System.out.println("Parked with ticket: " + ticket.getTicketId());

        Reciept reciept = parkingLot.unparkVehicle(ticket.getTicketId());
        System.out.println("Paid amount: " + reciept.getAmount());


    }
}

//src/
//        └── main/
//        └── java/
//        └── parkinglot/
//                ├── model/
//        │            ├── Vehicle.java
//                │    ├── VehicleType.java
//                │    ├── SpotType.java
//                │    ├── ParkingSpot.java
//                │    ├── ParkingFloor.java
//                │    ├── Ticket.java
//                │    └── Receipt.java
//                │
//        ├── strategy/
//        │       ├── SpotAssignmentStrategy.java
//                │    ├── NearestSpotStrategy.java
//                │    └── BestFitStrategy.java
//                │
//        ├── service/
//        │       └── ParkingLot.java
//                │
//                        └── App.java
