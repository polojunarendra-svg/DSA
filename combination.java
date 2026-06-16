import java.util.Scanner;
public class combination {
    
    public static long factorial(int num) {
        if (num < 0) return 0;
        long result = 1;
        for (int i = 1; i <= num; i++) {
            result *= i;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the n value: ");
        int n = sc.nextInt();
        System.out.print("Enter the r value (must be <= n): ");
        int r = sc.nextInt();
        if (r < 0 || r > n) {
            System.out.println("Invalid input: r must be between 0 and n.");
            return;
        }
        long num = factorial(n);
        long den1 = factorial(r);
        long den2 = factorial(n - r);
        double d = (double) num / (den1 * den2);
        System.out.println("The number of combinations (nCr) is: " + d);
    }
}


