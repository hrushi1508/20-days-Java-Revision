import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = scanner.nextLine();
        System.out.println("Enter Account Number:");
        String accountNumber = scanner.nextLine();
        System.out.println("Enter Initial Balance:");
        double initialBalance = scanner.nextDouble();
        BankAccount myAccount = new BankAccount(accountNumber,name,initialBalance);
        myAccount.displayAccountInfo();
    }
}