import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = scanner.nextLine();
        System.out.println("Enter Product ID:");
        String productId = scanner.nextLine();
        System.out.println("Enter Quantity:");
        int quantity = scanner.nextInt();
        System.out.println("Enter Unit Price:");
        double unitPrice = scanner.nextDouble();
        double totalAmount = calculateTotal(quantity, unitPrice);
        printBill(name, productId, quantity, unitPrice, totalAmount);
        scanner.close();
    }
    private static double calculateTotal(int qty, double price){
        if(qty >=10){
            return price * qty * 0.9; // 10% discount
        }
        else{
            return price * qty;
        }
    }
    private static void printBill(String customer, String product, int qty, double price, double total){
        System.out.println("\nCalculating bill......");
        System.out.println("Please wait second...\n");
        try {
            Thread.sleep(2000);
            System.out.println("Customer Name: " + customer);
            System.out.println("Product ID: " + product);
            System.out.println("Quantity: " + qty);
            System.out.println("Unit Price: " + price);
            if(qty >=10){
                System.out.println("Discount Applied: 10%");
            }
            System.out.println("Total Amount: " + total);
        } catch (NumberFormatException e){
            System.out.println("Invalid number format.");
        } 
        catch(Exception e){
            System.out.println("Error in processing bill.");
        }
        finally{
            System.out.println("Thank you for shopping with us!");
        }
    }
}