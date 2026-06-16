package BroCode.filesCRUD;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.FileWriter;

public class FileWirte1 {
    public static void main(String[] args) {
        try(FileWriter writer = new FileWriter("C:\\Users\\poloj\\OneDrive\\Desktop\\test.txt")){
              writer.write("I l;ike to Earn Money!");
              System.out.println("File has been written");
        }
        catch(IOException e){
         System.out.print("Could not Write the file!");
        }
    }
}
