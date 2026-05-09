package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;

public class FirstJdbc {
    public static void main(String[] args) {
        try {
            //Step 1: Load Driver
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Connection Successfull...");

            //Step 2: Connection Establishment

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","system");
            System.out.println("Connected Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
