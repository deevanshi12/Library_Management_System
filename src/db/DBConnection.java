package db;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static String url = "jdbc:mysql://localhost:3306/library_db";
    private static String username = "root";
    private static String password = "123456789";

    public static Connection getConnection() {
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connection established successfully!");
            return con;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
