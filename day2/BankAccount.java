
import java.util.Scanner;
interface Transaction{
    void deposite();
    void withdaw();
}
public class BankAccount implements Transaction{
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    Scanner scanner = new Scanner(System.in);
    BankAccount(String accountNumber, String accountHolderName, double initialBalance){
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
    }

    @Override
    public void deposite(){
        System.out.println("Enter deposit Amount:");
        double amount = scanner.nextDouble();
        if(amount > 0){
            try {
                System.out.println("Depositing Amount...");
                Thread.sleep(1000); // Simulating delay
                balance += amount;
            } catch (Exception e) {
                System.out.println("Error during deposit.");
            }
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
    
    @Override
    public void withdaw(){
        System.out.println("Enter withdrawal Amount:");
        double amount = scanner.nextDouble();
        if(amount > 0 && amount <= balance){
            try {
                System.out.println("Withdrawing Amount...");
                Thread.sleep(1000); // Simulating delay
                balance -= amount;
            } catch (Exception e) {
                System.out.println("Error during withdrawal.");
            }
            System.out.println("Withdrew: " + amount);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient funds.");
        }
    }
    protected void displayAccountInfo(){
        try {
            System.out.println("Fecthing Account Info...");
            Thread.sleep(2000); // Simulating delay
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Account Holder: " + accountHolderName);
            System.out.println("Balance: " + balance);
        } catch (Exception e) {
            System.out.println("Error fetching account info.");
        }
        
    }
    
}
class SavingsAccount extends BankAccount{
    private double interestRate = 0.04;
    SavingsAccount(String accountNumber, String accountHolderName, double initialBalance){
        super(accountNumber, accountHolderName, initialBalance);
    }
    public void intrestRate(){
        System.out.println("Savings Account Interest Rate: "+interestRate+"%");
    }
}

class CurrentAccount extends BankAccount{
    private double overdraftLimit = 1000;
    CurrentAccount(String accountNumber, String accountHolderName, double initialBalance){
        super(accountNumber, accountHolderName, initialBalance);
    }
    public void overdraftLimit(){
        System.out.println("Current Account Overdraft Limit: "+overdraftLimit);
    }
}