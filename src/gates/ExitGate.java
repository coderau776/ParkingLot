package gates;

import parking_spot.ParkingSpot;
import parking_spot.ParkingSpotManager;
import parking_spot.ParkingSpotManagerFactory;
import payment.CreditCardPayment;
import payment.PaymentManager;
import payment.PaymentMethod;
import payment.UPIPayment;

import java.util.HashMap;
import java.util.Map;

public class ExitGate {
    Map<PaymentMethod, PaymentManager> paymentManager;
    ParkingSpotManager parkingSpotManager;

    public ExitGate() {
        paymentManager = new HashMap<>();
        paymentManager.put(PaymentMethod.UPI, new PaymentManager(new UPIPayment()));
        paymentManager.put(PaymentMethod.CREDIT_CARD, new PaymentManager(new CreditCardPayment()));
    }

    public void handleVehicleExit(Ticket ticket, PaymentMethod paymentMethod) {
        parkingSpotManager = ParkingSpotManagerFactory.getParkingSpotManager(ticket.getVehicle().getType());
        ParkingSpot parkingSpot = ticket.getParkingSpot();
        double cost = computeCost(ticket, parkingSpot);
        paymentManager.get(paymentMethod).makePayment(cost);
        System.out.println("Payment for ticket " + ticket + " is successful");
        parkingSpotManager.removeVehicle(parkingSpot);
        System.out.println("Removed vehicle successfully...");
    }

    private double computeCost(Ticket ticket, ParkingSpot parkingSpot) {
        return (System.currentTimeMillis() - ticket.getStartTime()) * parkingSpot.getPrice();
    }
}
