package com.crimsonlogic.ridesharing.Vehicle;

public class Auto extends Vehicle {
    String Auto_type;
String Auto_color;
String Auto_no;
    public Auto(String auto_color, String auto_no, String Auto_type) {
        Auto_type = Auto_type;
        Auto_color = auto_color;
        Auto_no = auto_no;

    }
@Override
    void calculateFare(double Amount)
    {
        System.out.println("Auto fair calculated");
    }

}
