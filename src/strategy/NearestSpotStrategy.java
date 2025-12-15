package strategy;

import model.ParkingFloor;
import model.ParkingSpot;
import model.Vehicle;

import java.util.List;

public class NearestSpotStrategy implements SpotAssignmentStrategy{
    @Override
    public ParkingSpot findSpot(List<ParkingFloor> parkingFloors, Vehicle vehicle) {
        for(ParkingFloor floor : parkingFloors){
            ParkingSpot spot = floor.getParkingSpot(vehicle.getVehicleType());
            if(spot != null){
                return spot;
            }
        }
        return null;
    }
}
