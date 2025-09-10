package parking_spot;

import vehicle.VehicleType;

public class ParkingNotAvailableException extends Exception {
    public ParkingNotAvailableException(VehicleType vehicleType) {
        super("Parking is not available for " + vehicleType.name());
    }
}
