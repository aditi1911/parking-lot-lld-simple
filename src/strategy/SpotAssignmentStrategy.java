package strategy;

import model.ParkingFloor;
import model.ParkingSpot;
import model.Vehicle;

import java.util.List;

public interface SpotAssignmentStrategy {
    ParkingSpot findSpot(List<ParkingFloor> parkingFloors, Vehicle vehicle);
}
