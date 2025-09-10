package payment;

import payment.PaymentStrategy;

public class UPIPayment implements PaymentStrategy {
    @Override
    public boolean makePayment(double amount) {
        //logic for payment
        return true;
    }
}
