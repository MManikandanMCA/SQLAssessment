import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class App {
    public static void main(String[] args) throws Exception {
        String URL = "jdbc:postgresql://localhost:5432/assessment"; //Database URL
        String user = "postgres"; //Database user name
        String password = "abc@123"; //Database password

        String sql = "INSERT INTO employee (empcode, empname, empage, esalary) VALUES (?, ?, ?, ?)"; // SQL insert statement
        try { 
            Class.forName("org.postgresql.Driver"); // Load the PostgreSQL JDBC driver
            Connection con = DriverManager.getConnection(URL, user, password); // Establish the connection
            if(con != null){
                System.out.println("Connection established");
                PreparedStatement ps = con.prepareStatement(sql); // Create a PreparedStatement object
                // Insert row 1
                ps.setInt(1, 101);
                ps.setString(2, "Jenny");
                ps.setInt(3, 25);
                ps.setInt(4, 10000);
                ps.executeUpdate();

                // Insert row 2
                ps.setInt(1, 102);
                ps.setString(2, "Jacky");
                ps.setInt(3, 30);
                ps.setInt(4, 20000);
                ps.executeUpdate();

                // Insert row 3
                ps.setInt(1, 103);
                ps.setString(2, "Joe");
                ps.setInt(3, 20);
                ps.setInt(4, 40000);
                ps.executeUpdate();

                // Insert row 4
                ps.setInt(1, 104);
                ps.setString(2, "John");
                ps.setInt(3, 40);
                ps.setInt(4, 80000);
                ps.executeUpdate();

                // Insert row 5
                ps.setInt(1, 105);
                ps.setString(2, "Shameer");
                ps.setInt(3, 25);
                ps.setInt(4, 90000);
                ps.executeUpdate();

                System.out.println("All records inserted successfully!");

                ps.close(); // Close the PreparedStatement
                con.close(); // Close the connection

            }
            System.out.println("Connected to the database");
        }catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage()); // Handle SQL exceptions
        } 
        catch (ClassNotFoundException e) {
            System.out.println("Driver not loaded: " + e.getMessage()); // Handle Class not found exceptions
        }
    }
}
