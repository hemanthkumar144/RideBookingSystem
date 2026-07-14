package com.crimsonlogic.ridesharing.customer;
import  com.crimsonlogic.ridesharing.Vehicle.*;
import com.crimsonlogic.ridesharing.payments.*;
import com.crimsonlogic.ridesharing.payments.PaymentGateway;
public class Customer {
    private String name;
    private String phone_no;
    private String gender;

    public Customer(String name, String phone_no, String gender) {
        this.name = name;
        this.phone_no = phone_no;
        this.gender = gender;
    }
    void bookRide(Vehicle vehicle) {
        System.out.println("Ride Booked");
    }

    void makePayment(PaymentGateway gateway) {
        gateway.payAmount(250.00);
    }
    public void display_Customer_Details()
    {
        System.out.println("Customer Name"+this.name);
        System.out.println("Mobile_no"+this.phone_no);
        System.out.println("Customer Gender"+this.gender);
    }

}
