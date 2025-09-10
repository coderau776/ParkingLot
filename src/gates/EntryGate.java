package gates;

import parking_spot.ParkingNotAvailableException;
import parking_spot.ParkingSpotManager;
import parking_spot.ParkingSpotManagerFactory;
import vehicle.Vehicle;
import vehicle.VehicleType;

public class EntryGate {
    public Ticket parkVehicle(String vehicleNumber, VehicleType vehicleType) {
        try {
            ParkingSpotManager parkingSpotManager = ParkingSpotManagerFactory.getParkingSpotManager(vehicleType);
            Ticket ticket = parkingSpotManager.parkVehicle(new Vehicle(vehicleNumber, vehicleType));
            System.out.println("Parked the vehicle, ticket : "+ticket);
            return ticket;
        } catch (ParkingNotAvailableException parkingNotAvailableException) {
            System.out.println("Simon go back. " + parkingNotAvailableException.getMessage());
            return null;
        } catch (Exception e) {
            System.out.println("Something wen wrong. " + e.getMessage());
            return null;
        }
    }
}
