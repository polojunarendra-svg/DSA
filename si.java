import java.util.Scanner;

public class si {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the amount (Principal):");
        double amount = sc.nextDouble();

        System.out.println("Enter the duration (Years):");
        double time = sc.nextDouble();

        System.out.println("Enter the interest rate (Percentage):");
        // We divide by 100.0 (a double) to keep the decimal precision
        double rate = sc.nextDouble() / 100.0;

        // Simple Interest Formula: SI = P * R * T
        double SI = amount * time * rate;

        System.out.println("Simple interest is: " + SI);
        
        sc.close(); // Good practice to close the scanner
    }
}