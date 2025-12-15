package model;

public class ParkingSpot {
    private String id;
    private Boolean isAvailable;
    private SpotType spotType;
    private Vehicle vehicle;

    public ParkingSpot(String id, SpotType spotType){
        this.id = id;
        this.spotType = spotType;
        isAvailable = true;
    }

    public String getId() {
        return id;
    }

    public Boolean isAvailable() {
        return isAvailable;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public Vehicle getCurrentVehicle() {
        return vehicle;
    }

    public void park(Vehicle vehicle){
        this.vehicle = vehicle;
        isAvailable=false;
    }

    public void unpark(){
        this.vehicle=null;
        isAvailable=true;
    }
}
