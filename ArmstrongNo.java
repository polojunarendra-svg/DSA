import java.util.Scanner;

class ArmstrongNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: "); 
        int n = sc.nextInt();
        int ogno= n; 
        int res = 0;
        String s = String.valueOf(n);
        int nosz = s.length(); 
        while (n> 0) {
            int remainder = n % 10; 
            res += (int) Math.pow(remainder, nosz); 
            n = n / 10; 
        }

        if (res == ogno) {
            System.out.println(ogno+ " is an Armstrong number.");
        } else {
            System.out.println(ogno + " is not an Armstrong number.");
        }
    }
}
