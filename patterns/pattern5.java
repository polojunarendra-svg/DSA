import java.util.Scanner;

public class pattern5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for(int i = 1; i <= 2 * n - 1; i++){
            
            int columnsInRow = i;
            if(i > n) {
                columnsInRow = 2 * n - i;
            }

            for(int j = 0; j < columnsInRow; j++){
               System.out.print("*");
            }
            System.out.println();
        }
    }
}

