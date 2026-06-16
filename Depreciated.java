import java.util.Scanner;
public class Depreciated {
    public static void main(String[] args){
     Scanner sc = new Scanner(System.in);
     System.out.print("Enter your the Assot value:");//Original price of the product 
     int a= sc.nextInt();
     System.out.print("ENter the salavage value :");//Product price after it is used or second hand price 
     int b= sc.nextInt();
     System.out.print("Enter the useful years :");//How many years that product will eork properly
     int c= sc.nextInt();
     float f= a-b/c;
     System.out.print(f);
    }
}
