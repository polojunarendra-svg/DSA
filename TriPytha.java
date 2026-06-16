import java.util.Scanner;
class TripPytha{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the 2 sides :");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.print("Enter the pythagorus side :");
        int c= sc.nextInt();
        TripPytha tp = new TripPytha();
        tp.checkPytha(a, b, c);
    }
    public void checkPytha(int a,int b,int c){
      double d=a*=a;
      double e= b*=b;
       double f=c*=c;
       if(d+e==f){
        System.out.print(d+e+f+"Follow pyrhagorus therom");
       }

    }
}