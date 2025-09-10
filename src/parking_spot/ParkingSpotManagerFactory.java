package parking_spot;

import vehicle.VehicleType;

import java.util.HashMap;
import java.util.Map;

public class ParkingSpotManagerFactory {

    private static final Map<VehicleType, ParkingSpotManager> parkingSpotManagerMap;
    static {
        parkingSpotManagerMap = new HashMap<>();
        parkingSpotManagerMap.put(VehicleType.CAR, CarParkingSpotManager.getInstance());
        parkingSpotManagerMap.put(VehicleType.BIKE, BikeParkingSpotManager.getInstance());
    }

    public static ParkingSpotManager getParkingSpotManager(VehicleType vehicleType) {
       return parkingSpotManagerMap.get(vehicleType);
    }
}
