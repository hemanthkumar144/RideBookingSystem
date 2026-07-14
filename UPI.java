package com.crimsonlogic.ridesharing.payments;

public class UPI implements PaymentGateway {
    @Override
    public void payAmount(double Amount) {
        System.out.println("Payment is Successful");
    }


}
