package payment;

import payment.PaymentStrategy;

public class CreditCardPayment implements PaymentStrategy {

    @Override
    public boolean makePayment(double amount) {
        // logic for payment
        return false;
    }
}
