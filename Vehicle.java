package com.crimsonlogic.ridesharing.Vehicle;
public abstract class Vehicle {

    abstract void calculateFare(double Amount);
    public void startRide() {
        System.out.println("Ride Started");
    }

   public void stopRide() {
        System.out.println("Ride Ended");
    }


}
