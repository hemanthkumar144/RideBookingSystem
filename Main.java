import com.crimsonlogic.*;
import com.crimsonlogic.ridesharing.Vehicle.Bike;
import com.crimsonlogic.ridesharing.Vehicle.Vehicle;
import com.crimsonlogic.ridesharing.customer.Customer;
import com.crimsonlogic.ridesharing.payments.UPI;

import java.sql.SQLOutput;
import java.util.*;
public class Main {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("=======================Ride Booking System=========================");
        System.out.println("enter your Details");
        Customer customer =new Customer("hemanth","903289823","male");
        customer.display_Customer_Details();
        System.out.println("choose the vehicle type");
        System.out.println("1.Bike");
        System.out.println("2.Auto");
        System.out.println("3.Cab");
        System.out.println("4.ElectricBike");
        int option =sc.nextInt();
        switch (option)
        {
            case 1:
                Bike vehicle=new Bike("fuel","KA02KY1673","Red");
                vehicle.DisplayBikeDetails();
                vehicle.startRide();
                vehicle.stopRide();
                vehicle.calculateFare(150.0);

        }

    }
}
