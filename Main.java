
import com.crimsonlogic.ridesharing.payments.*;
import com.crimsonlogic.ridesharing.Vehicle.*;
import com.crimsonlogic.ridesharing.customer.*;
import com.crimsonlogic.ridesharing.Driver.*;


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
        System.out.println();
        Driver driver=new Driver();
        int option =sc.nextInt();
        switch (option)
        {
            case 1:
                Bike bike=new Bike("fuel","KA02KY1673","Red");
                driver.acceptRide();
                bike.DisplayBikeDetails();
                bike.startRide();
                bike.stopRide();
                bike.calculateFare(10);
                break;

            case 2:
                Auto auto =new Auto("Green","KA20KY2930","Feul");
                driver.acceptRide();
                auto.DisplayautoDetails();
                auto.startRide();
                auto.stopRide();
                auto.calculateFare(10);
                break;
            case 3:
                Cab cab=new Cab("AC","KA93TY3324","RED");
                driver.acceptRide();
                cab.DisplayCabDetails();
                cab.startRide();
                cab.stopRide();
                cab.calculateFare(10);
                break;
            case 4:
                ElectricBike electricBike=new ElectricBike("Battery","AP02XE0144","Black","50");
                driver.acceptRide();
                electricBike.DisplayBikeDetails();
                electricBike.startRide();
                electricBike.stopRide();
                electricBike.calculateFare(10);
                break;
        }
        System.out.println("===========================================================================================");
        System.out.println("Please Select the Payment Method");
        System.out.println("1.UPI");
        System.out.println("2.Wallet");
        System.out.println("credit Card");
        System.out.println();
        int payment_option =sc.nextInt();
        switch (payment_option)
        {
            case 1:
                UPI upi=new UPI();
                upi.payAmount(150);
                break;
            case 2:
                Wallet wallet=new Wallet();
                wallet.payAmount(150);
                break;
            case 3:
                CreditCard creditcard=new CreditCard();
                creditcard.payAmount(150);
                break;
            default:
                System.out.println("Enter valid options");
        }
        System.out.println("===============================================================================================");
        System.out.println("Thank you for your Ride");
    }
}
