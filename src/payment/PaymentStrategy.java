package payment;

public interface PaymentStrategy {
    boolean makePayment(double amount);
}
