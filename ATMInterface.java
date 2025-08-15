import java.util.ArrayList;
import java.util.Scanner;

public class ATMInterface {
    private static double balance = 1000.00; // Initial balance
    private static ArrayList<String> transactions = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String userId = "user123";
        String userPin = "1234";

        System.out.print("Enter User ID: ");
        String inputId = sc.nextLine();
        System.out.print("Enter PIN: ");
        String inputPin = sc.nextLine();

        if (inputId.equals(userId) && inputPin.equals(userPin)) {
            System.out.println("Login successful!\n");
            menu();
        } else {
            System.out.println("Invalid User ID or PIN.");
        }
    }

    private static void menu() {
        while (true) {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Transactions History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    showTransactionHistory();
                    break;
                case 2:
                    withdraw();
                    break;
                case 3:
                    deposit();
                    break;
                case 4:
                    transfer();
                    break;
                case 5:
                    System.out.println("Thank you for using our ATM. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void showTransactionHistory() {
        System.out.println("\n--- Transaction History ---");
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (String t : transactions) {
                System.out.println(t);
            }
        }
    }

    private static void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactions.add("Withdrew: ₹" + amount);
            System.out.println("Withdrawal successful. Remaining balance: ₹" + balance);
        } else {
            System.out.println("Invalid amount or insufficient funds.");
        }
    }

    private static void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();
        if (amount > 0) {
            balance += amount;
            transactions.add("Deposited: ₹" + amount);
            System.out.println("Deposit successful. New balance: ₹" + balance);
        } else {
            System.out.println("Invalid amount.");
        }
    }

    private static void transfer() {
        sc.nextLine(); // Consume newline
        System.out.print("Enter recipient's name: ");
        String recipient = sc.nextLine();
        System.out.print("Enter amount to transfer: ");
        double amount = sc.nextDouble();

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactions.add("Transferred: ₹" + amount + " to " + recipient);
            System.out.println("Transfer successful. Remaining balance: ₹" + balance);
        } else {
            System.out.println("Invalid amount or insufficient funds.");
        }
    }
}