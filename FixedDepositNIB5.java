import java.util.Scanner;

public class FixedDepositNIB5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice = "y";

        while (choice=="y" || choice == "Y") {
            
            System.out.println("Enter Principal (Rs. 1000+): ");
            double P = sc.nextDouble();
            if (P < 1000) {
                System.out.println("Deposit amount must be at > 1000.");
                continue;
            }

            System.out.println("Enter Annual Rate (8-12)% : ");
            double annualRate = sc.nextDouble();
            if (annualRate < 8 || annualRate > 12) {
                System.out.println("annualRate must be between 8% and 12%.");
                continue;
            }

            System.out.println("Enter Years (Max 5): ");
            double years = sc.nextDouble();
            if (years > 5 || years <= 0  ){
                System.out.println("years must be between 1 and 5.");
                continue;
            }

            
            double monthlyRate = (annualRate / 100) / 12;
            double months = years * 12;
            
            
            double A = P * Math.pow((1 + monthlyRate), months);
            
            double feeRate = 0.005; // 0.5%
            double fee = A * feeRate;
            double finalAmount = A - fee;

            
            System.out.println("\n--- FD RESULTS ---");
            System.out.println("Principal (P): Rs. " + P);
            System.out.println("Annual Rate: " + annualRate + "%");
            System.out.println("Monthly Rate: " + monthlyRate);
            System.out.println("Years: " + years);
            System.out.println("Total Months: " + months);
            System.out.println("Maturity Amount (A): Rs. " + A);
            System.out.println("Fee Rate: " + feeRate + " (0.5%)");
            System.out.println("Fee Amount: Rs. " + fee);
            System.out.println("Final Amount: Rs. " + finalAmount);
            System.out.println("------------------\n");

            System.out.print("Calculate another? (y/n): ");
            choice = sc.next();
        }
        sc.close();
    }
}