import java.util.Scanner;
public class revstr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(":");
        String str =sc.nextLine();
        StringBuilder sb= new StringBuilder(str);
        System.out.println(sb.reverse());


    }
}
