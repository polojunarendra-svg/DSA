import java.util.Scanner;
public class LCM {
    public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
       System.out.print("Enter the 2 numbers :");
       int a = sc.nextInt();
       int b = sc.nextInt();
       int hcf = 1,i=1;
       while(i<=a && i<=b){
        if(a%i==0 && b%i==0){
            hcf=i;
        }
            i++;
        
    

        //System.out.print("HCF is "+ hcf);
        double  lcm = a*b/hcf;
        System.out.println(lcm);
    }
       

    }
}
