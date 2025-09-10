package payment;

public class PaymentManager {
    PaymentStrategy paymentStrategy;
    public PaymentManager(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
    public boolean makePayment(double amt) {
        return paymentStrategy.makePayment(amt);
    }
}
