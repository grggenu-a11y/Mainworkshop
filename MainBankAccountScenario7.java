import java.util.Scanner;

class BankAccount {
    String accountNumber;
    String holderName;
    double balance;

    
    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println(holderName + " deposited: Rs. " + amount);
    }

    
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println(holderName + " withdrew: Rs. " + amount);
        } else {
            System.out.println("Insufficient balance for " + holderName);
        }
    }

    
    public void displayCurrentBalance() {
        System.out.println("Account: " + accountNumber + " | Holder: " + holderName + " | Balance: Rs. " + balance);
    }
}


public class MainBankAccountScenario7 {
    public static void main(String[] args) {
        
        
        BankAccount acc1 = new BankAccount();
        acc1.accountNumber = "101";
        acc1.holderName = "Gyanu";
        acc1.balance = 10000.0;

        
        BankAccount acc2 = new BankAccount();
        acc2.accountNumber = "102";
        acc2.holderName = "Ganga";
        acc2.balance = 5000.0;

        
        acc1.deposit(5000);      
        acc1.withdraw(15000);   

        acc2.deposit(2000);     
        acc2.withdraw(10000);    

        System.out.println("\n--- Final Account Status ---");
       
        acc1.displayCurrentBalance();
        acc2.displayCurrentBalance();
    }
}