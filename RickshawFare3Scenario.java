import java.util.Scanner;

public class RickshawFare3Scenario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Distance (km): ");
        double km = sc.nextDouble();
        
        System.out.print("Enter Time (min): ");
        double mins = sc.nextDouble();
        
        System.out.print("Is customer a Local? (y/n): ");
        boolean isLocal = sc.next().equalsIgnoreCase("y") ? true : false;
        
        System.out.print("Is it Night time? (y/n): ");
        boolean isNight = sc.next().equalsIgnoreCase("y") ? true : false;


        double fare = 50 + (km * 30) + (mins * 5);

        
        fare = (isLocal && km > 5) ? (fare * 0.90) : fare;

        
        fare = isNight ? (fare * 1.20) : fare;

        
        System.out.println("Total Fare: Rs. " + Math.round(fare));
        
        
        sc.close();
    }
}