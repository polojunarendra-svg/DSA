import java.util.Scanner;
public class evenodd {
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter the number :");
       int n = sc.nextInt();
       if(n%2==0)
        {
         System.out.println("Entered number is even number :"+n);
                }
                        else if  (n%2!=0){
            System.out.print("Entered number is odd number :"+n);
        } 
        else{
            System.out.println("Entered invalid input reenter the inpput with different number ");
        }
    }
}
