package parking_spot;

import gates.Ticket;
import vehicle.Vehicle;

import java.util.List;

public abstract class ParkingSpotManager {
    List<ParkingSpot> parkingSpots;

    public Ticket parkVehicle(Vehicle vehicle) throws ParkingNotAvailableException {
        ParkingSpot parkingSpot = findParkingSpot();
        parkingSpot.parkVehicle(vehicle);
        return generateTicket(vehicle, parkingSpot);
    }

    private Ticket generateTicket(Vehicle vehicle, ParkingSpot parkingSpot) {
        return new Ticket(vehicle, parkingSpot);
    }

    public abstract ParkingSpot findParkingSpot() throws ParkingNotAvailableException;

    public abstract List<ParkingSpot> addParkingSpots(int numberOfSpots);
    public void removeVehicle(ParkingSpot parkingSpot) {
        parkingSpot.removeVehicle();

    }
}
