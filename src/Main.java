import gates.EntryGate;
import gates.ExitGate;
import gates.Ticket;
import parking_spot.ParkingSpotManagerFactory;
import payment.PaymentMethod;
import vehicle.VehicleType;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        initializeParkingLot(30, 20);
        EntryGate entryGate = new EntryGate();
        Ticket ticket1 = entryGate.parkVehicle("MH 31 FJ 7584", VehicleType.BIKE);
        Ticket ticket2 = entryGate.parkVehicle("KA 03 JT 1277", VehicleType.CAR);
        Ticket ticket3 = entryGate.parkVehicle("MH 32 FJ 7584", VehicleType.BIKE);
        Ticket ticket4 = entryGate.parkVehicle("KA 04 JT 1277", VehicleType.CAR);
        Ticket ticket5 = entryGate.parkVehicle("MH 33 FJ 7584", VehicleType.BIKE);
        Ticket ticket6 = entryGate.parkVehicle("KA 05 JT 1277", VehicleType.CAR);
        Thread.sleep(3000);
        ExitGate exitGate = new ExitGate();
        exitGate.handleVehicleExit(ticket1, PaymentMethod.UPI);
        exitGate.handleVehicleExit(ticket2, PaymentMethod.CREDIT_CARD);
        exitGate.handleVehicleExit(ticket3, PaymentMethod.UPI);
        exitGate.handleVehicleExit(ticket4, PaymentMethod.CREDIT_CARD);
        exitGate.handleVehicleExit(ticket5, PaymentMethod.UPI);
        exitGate.handleVehicleExit(ticket6, PaymentMethod.CREDIT_CARD);


    }

    private static void initializeParkingLot(int carSpots, int bikeSpots) {
        ParkingSpotManagerFactory.getParkingSpotManager(VehicleType.CAR).addParkingSpots(carSpots);
        ParkingSpotManagerFactory.getParkingSpotManager(VehicleType.BIKE).addParkingSpots(bikeSpots);
    }
}