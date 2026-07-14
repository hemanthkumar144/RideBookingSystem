package com.crimsonlogic.ridesharing.Vehicle;
import com.crimsonlogic.ridesharing.Vehicle.Bike;
class ElectricBike extends Bike{
String Bike_Mileage;
     ElectricBike(String bike_type, String bike_no, String bike_color ,String Bike_Mileage) {
        super(bike_type, bike_no, bike_color);
        this.Bike_Mileage=Bike_Mileage;
    }

    public void chargeBattery() {

        System.out.println("Charging Bike");
    }

    public void calculateFare(double Amount) {
        System.out.println("Bike Fare");
    }
}