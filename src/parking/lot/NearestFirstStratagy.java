package parking.lot;

import java.util.List;
import java.util.Optional;

public class NearestFirstStratagy implements ParkingStratagy {
    @Override
    public Optional<ParkingSpot> findSpot(List<ParkingFloor> parkingFloors, Vehicle vehicle) {
        return Optional.empty();
    }
}
