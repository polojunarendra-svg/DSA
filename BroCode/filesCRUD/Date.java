package BroCode.filesCRUD;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Date {
public static void main(String[] args) {
    LocalDateTime dateTime = LocalDateTime.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-mm--yyyy HH-MM-SS ");
    String newDateTime = dateTime.format(formatter);
    System.out.print(newDateTime);
} 
}
