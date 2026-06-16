package BroCode;

import java.util.Scanner;

public class Banker {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        double balance = 10.99;
        boolean isRunning = true;
        int choice;

        while (isRunning) {

            System.out.println("**********************");
            System.out.println("   BANKING PROGRAM   ");
            System.out.println("**********************");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    showBalance(balance);
                    break;

                case 2:
                    balance += deposit();
                    break;

                case 3:
                    balance -= withdraw(balance);
                    break;

                case 4:
                    isRunning = false;
                    System.out.println("Thank you! Have a nice day.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        sc.close();
    }

    static void showBalance(double balance) {
        System.out.println("**********************");
        System.out.printf("Balance: $%.2f\n", balance);
        System.out.println("**********************");
    }

    static double deposit() {
        double amount;

        System.out.print("Enter amount to deposit: ");
        amount = sc.nextDouble();

        if (amount < 0) {
            System.out.println("Amount cannot be negative.");
            return 0;
        }

        return amount;
    }

    static double withdraw(double balance) {
        double amount;

        System.out.print("Enter amount to withdraw: ");
        amount = sc.nextDouble();

        if (amount > balance) {
            System.out.println("Insufficient funds.");
            return 0;
        }

        if (amount < 0) {
            System.out.println("Amount cannot be negative.");
            return 0;
        }

        return amount;
    }
}