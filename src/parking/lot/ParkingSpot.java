package parking.lot;

import java.util.Optional;

public class ParkingSpot {

    private VehicleSize spotSize;
    private String spotId;
    private Optional<Vehicle> parkedVehicle;
    private boolean isOccupied;

    public boolean canFitVehicle(Vehicle vehicle) {
        return false;
    }

    public void parkVehicle(Vehicle vehicle) {

    }

    public void unparkVehicle(Vehicle vehicle) {

    }

    public boolean isAvailable() {
        return !isOccupied;
    }
}
