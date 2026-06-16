package BroCode;
import java.util.Scanner;

public class MadLibsGame {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
      String adjective1;
      System.out.print("Enter  an adjextive (description):");
      adjective1 = sc.nextLine();
      System.out.print("Enter a noun (animal or person):");
       String noun1 =sc.nextLine();
       System.out.print("Enter an adjectice (d3scription):");
       String adjective2 = sc.nextLine();
       System.out.print("Enter a verb and with -ing (action):");
       String verb1 = sc.nextLine();
       System.out.print("Enter an adjective (description):");
         String adjective3 = sc.nextLine();
         System.out.println("T%oday I went to a " + adjective1 +"Zoo");
         System.out.println("In an exhibit I saw a "+noun1 +".");
         System.out.println(noun1 + "Was "+ adjective2+ " and " +verb1+"!");
         System.out.print("Was" + adjective3 +"!");
         sc.close();

    }
}
