import java.util.Scanner;

public class numpalindrom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: "); 
        int n = sc.nextInt();
        int original_n = n; 
        int b = 0;
        int ans = 0;
        while (n > 0) {
            b = n % 10;
            n = n / 10;
            ans = ans * 10 + b;
        }
        System.out.println("The reversed number is: " + ans); 
        if (original_n == ans) {
            System.out.println(original_n + " is a palindrome.");
        } else {
            System.out.println(original_n + " is not a palindrome.");
        }

    }
}
