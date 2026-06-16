package BroCode.filesCRUD;

import java.sql.*;

public class JDBC {
    public static void main(String[] args) {
        // Database connection details
     String url = "jdbc:mysql://localhost:3307/Brocode";        String uname = "brocode";
        String pass = "NARENDRA";

        // SQL query
        String query = "SELECT first_name, last_name FROM employe WHERE Employe_Id = 4";

        try {
            // Load MySQL driver (modern version)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            Connection con = DriverManager.getConnection(url, uname, pass);

            // Create statement
            Statement st = con.createStatement();

            // Execute query
            ResultSet rs = st.executeQuery(query);

            // Process result
            if (rs.next()) {
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                System.out.println(firstName + " " + lastName);
            }

            // Close resources
            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}