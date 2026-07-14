package com.crimsonlogic.ridesharing.Vehicle;
import com.crimsonlogic.ridesharing.Vehicle.Bike;
public class ElectricBike extends Bike implements Chargeable{
String Bike_Mileage;

    public ElectricBike(String bike_type, String bike_no, String bike_color, String bike_Mileage) {
        super(bike_type, bike_no, bike_color);
        Bike_Mileage = bike_Mileage;
    }

    @Override
    public void DisplayBikeDetails() {
        super.DisplayBikeDetails();
        System.out.println("60kms");
    }

    public void ChargeBattery() {

        System.out.println("Charging Bike");
    }

    public void calculateFare(int kms) {
        System.out.println("ElectricBike Fare calculated");
    }


}