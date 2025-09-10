package parking_spot;

import vehicle.VehicleType;

import java.util.ArrayList;
import java.util.List;

public class BikeParkingSpotManager extends ParkingSpotManager{
    private static final BikeParkingSpotManager bikeParkingSpotManager = new BikeParkingSpotManager();
    @Override
    public List<ParkingSpot> addParkingSpots(int numberOfSpots) {
        this.parkingSpots = new ArrayList<>();
        for (int i = 0; i < numberOfSpots; i++) {
            this.parkingSpots.add(new ParkingSpot(i, 10, ParkingSpotType.BIKE));
        }
        return this.parkingSpots;
    }

    @Override
    public ParkingSpot findParkingSpot() throws ParkingNotAvailableException {
        return this.parkingSpots
                .stream()
                .filter(ParkingSpot::isEmpty).findFirst()
                .orElseThrow(() -> new ParkingNotAvailableException(VehicleType.BIKE));
    }
    public static BikeParkingSpotManager getInstance() {
        return bikeParkingSpotManager;
    }
}
