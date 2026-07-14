package com.crimsonlogic.ridesharing.Vehicle;
public class Cab extends Vehicle {
    public String cab_type;
    public String cab_no;
    void Cab(String cab_type,String cab_no)
    {
        cab_type=this.cab_type;
        cab_no=this.cab_no;
    }
void DisplayCabDetails()
{
    System.out.println(this.cab_type);
    System.out.println(this.cab_no);
}

    @Override
    void calculateFare(double Amount)
    {
        System.out.println("cab fair calculated");
    }
}
