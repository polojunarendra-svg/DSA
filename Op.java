import java.util.Scanner;

class Op {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter operator (+, -, *, /): ");
        char c = sc.next().charAt(0);

        if (c == '+') {
            System.out.println("Result: " + (a + b));
        } 
        else if (c == '-') {
            System.out.println("Result: " + (a - b));
        } 
        else if (c == '/') {
            if (b != 0) {
                System.out.println("Result: " + (a / b));
            } else {
                System.out.println("Error: Division by zero is not allowed.");
            }
        } 
        else if (c == '*') {
            System.out.println("Result: " + (a * b));
        } 
        else {
            System.out.println("Entered invalid operator");
        }
        
        
    }
}