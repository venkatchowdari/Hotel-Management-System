package hotel.management.system;

import java.sql.Connection;
import java.sql.*;
import static java.sql.DriverManager.getConnection;


public class Conn {

    Connection c;
    Statement s;
    Conn(){
        try {
            System.out.println("came she");
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = getConnection("jdbc:sql://localhost:3306/hotelmanagementsystem", "root", "Mvc@1177");
            s = c.createStatement();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args){
        new Conn();
    }
}
