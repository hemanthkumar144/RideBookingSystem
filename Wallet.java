package com.crimsonlogic.ridesharing.payments;

public class Wallet implements PaymentGateway{
    @Override
    public void payAmount(double Amount) {
        System.out.println("Paid using Wallet");
    }

}
