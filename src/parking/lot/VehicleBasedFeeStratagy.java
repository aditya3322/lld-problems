package parking.lot;

import java.util.Map;

public class VehicleBasedFeeStratagy implements FeeStratagy {

    private Map<VehicleSize, Double> HOURLY_RATE;

    @Override
    public double calculateParkingFee(ParkingTicket parkingTicket) {
        return 0;
    }
}
