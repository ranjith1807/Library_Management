import java.util.Scanner;
import java.sql.*;
public class Main{
    public static Scanner input=new Scanner(System.in);
    public static Connection connection;
    
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/madhavan","root","M00kkandi.");
        
        } catch (Exception e) {
        }
        new Login();
    }
}