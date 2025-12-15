package model;

import java.util.List;

public class ParkingFloor {
    private final int floorNumber;
    private final List<ParkingSpot> parkingSpots;

    public ParkingFloor(int floorNumber, List<ParkingSpot> parkingSpots){
        this.floorNumber = floorNumber;
        this.parkingSpots = parkingSpots;
    }

    public int getFloorNumber(){
        return floorNumber;
    }

    public List<ParkingSpot> getParkingSpots(){
        return parkingSpots;
    }

    public ParkingSpot getParkingSpot(VehicleType vehicleType){
        SpotType spotType = mapVehicleToType(vehicleType);
        for(ParkingSpot spot : parkingSpots){
            if(spot.isAvailable() && canFit(spot.getSpotType(), spotType)){
                return spot;
            }
        }
        return null;
    }

    private SpotType mapVehicleToType(VehicleType vt){
        return switch (vt){
            case SIX_WHEELER -> SpotType.LARGE;
            case FOUR_WHEELER -> SpotType.MEDIUM;
            case TWO_WHEELER -> SpotType.SMALL;
        };
    }

    private boolean canFit(SpotType spot, SpotType required){
        return spot.ordinal() >= required.ordinal();
    }
}
