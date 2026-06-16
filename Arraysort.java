import java.util.Arrays;
import java.util.Scanner;
class Arraysort{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        for(int i =0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}