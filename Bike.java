package com.crimsonlogic.ridesharing.Vehicle;

public class Bike extends Vehicle{
    String Bike_type;
    String Bike_no;
    String Bike_color;

    public Bike(String bike_type, String bike_no, String bike_color) {
        Bike_type = bike_type;
        Bike_no = bike_no;
        Bike_color = bike_color;
    }
public void DisplayBikeDetails()
{
    System.out.println(this.Bike_color);
    System.out.println(this.Bike_no);
    System.out.println(this.Bike_color);
}
    @Override
    public void calculateFare(double Amount)
    {
        System.out.println("fair calculated");
    }
}
