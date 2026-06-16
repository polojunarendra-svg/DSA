import java.util.ArrayList;
import java.util.Scanner;
class Array{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<String> strings = new ArrayList<>();
        while(true){
            String str = sc.nextLine();
            if(str.equals("exit")){break;}
            strings.add(str);
            
        }
         String longest=" ";
        for(String str: strings){
          System.out.println(str.length()+" "+str);
         if(str.length()>longest.length()){
            longest = str ;
         }
        }
        System.out.println(longest+" "+longest.length());
    }
}