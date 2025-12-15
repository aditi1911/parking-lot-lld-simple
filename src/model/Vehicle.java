package model;

public class Vehicle {
    private final String VehicleNo;
    private final VehicleType VehicleType;

    public Vehicle(String vehicleNo, VehicleType vt){
        this.VehicleNo = vehicleNo;
        this.VehicleType = vt;
    }

    public VehicleType getVehicleType() {
        return VehicleType;
    }

    public String getVehicleNo() {
        return VehicleNo;
    }

}
