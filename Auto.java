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
    public void DisplayautoDetails()
    {
        System.out.println(Auto_type);
        System.out.println(Auto_color);
        System.out.println(Auto_no);
    }

@Override
public void calculateFare(int kms)
    {
        System.out.println("Auto fair calculated");
    }

}
