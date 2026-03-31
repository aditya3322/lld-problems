package parking.lot;

import java.util.List;
import java.util.Optional;

public interface ParkingStratagy {

    public Optional<ParkingSpot> findSpot(List<ParkingFloor> parkingFloors, Vehicle vehicle);
}
