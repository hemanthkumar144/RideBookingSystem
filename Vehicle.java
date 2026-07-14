package com.crimsonlogic.ridesharing.Vehicle;
public abstract class Vehicle {

    abstract void calculateFare(int kms);
    public void startRide() {
        System.out.println("Ride Started");
    }

   public void stopRide() {
        System.out.println("Ride Ended");
    }


}
