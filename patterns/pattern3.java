import java.util.Scanner;
public class pattern3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no.of rows:");
        int n = sc.nextInt();
        for(int i =0;i<n+1;i++){
            for(int j=i+1;j<n+1;j++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
    }
}
