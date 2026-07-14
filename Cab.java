package com.crimsonlogic.ridesharing.Vehicle;
public class Cab extends Vehicle {
    public String cab_type;
    public String cab_no;
    public String cab_color;

    public Cab(String cab_type, String cab_no, String cab_color) {
        this.cab_type = cab_type;
        this.cab_no = cab_no;
        this.cab_color = cab_color;
    }

    public void DisplayCabDetails()
{
    System.out.println(this.cab_type);
    System.out.println(this.cab_no);
    System.out.println(this.cab_color);
}

    @Override
    public void calculateFare(int kms)
    {

        System.out.println("cab fair calculated");
    }
}
