package parking_spot;

import vehicle.VehicleType;

import java.util.ArrayList;
import java.util.List;

public class CarParkingSpotManager extends ParkingSpotManager {
    private static final CarParkingSpotManager carParkingSpotManager = new CarParkingSpotManager();
    private CarParkingSpotManager() {

    }
    @Override
    public List<ParkingSpot> addParkingSpots(int numberOfSpots) {
        this.parkingSpots = new ArrayList<>();
        for (int i = 0; i < numberOfSpots; i++) {
            this.parkingSpots.add(new ParkingSpot(i, 20, ParkingSpotType.CAR));
        }
        return this.parkingSpots;
    }

    @Override
    public ParkingSpot findParkingSpot() throws ParkingNotAvailableException {
        return this.parkingSpots
                .stream()
                .filter(ParkingSpot::isEmpty).findFirst()
                .orElseThrow(() -> new ParkingNotAvailableException(VehicleType.CAR));
    }

    public static CarParkingSpotManager getInstance() {
        return carParkingSpotManager;
    }
}
