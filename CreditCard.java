package com.crimsonlogic.ridesharing.payments;

public class CreditCard implements PaymentGateway{
    @Override
    public void payAmount(double Amount) {
        System.out.println("Paid using Credit Card");
    }
}
