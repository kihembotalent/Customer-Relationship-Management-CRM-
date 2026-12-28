package crm_system;
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class DBConnection {

    private static final String URL  = "jdbc:mysql://localhost:3306/crm_system";
    private static final String USER = "root";
    private static final String PASS = "TALENTK123";   // your MySQL password, empty if none

    public static Connection getConnection() {
        try {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");   // connector 8.x
            } catch (ClassNotFoundException e) {
                Class.forName("com.mysql.jdbc.Driver");      // connector 5.x
            }
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Database connection failed: " + e.getMessage());
            return null;
        }
    }
}