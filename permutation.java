import java.util.Scanner;
class permutation{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the r and n value ");
        int r = sc.nextInt();
        int n=sc.nextInt();
        for(int i=0;i<=n;i++){
            n*=n-1;
        }
        double d = (double)n-r;
        for(int j =0;j<=d;j++){
            d*=d-1;
        }
        System.out.print(n/d);
    }
}