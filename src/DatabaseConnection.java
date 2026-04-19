import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// ABSTRACTION: hides the complexity of DB connection from the rest of the app
// SINGLETON PATTERN: only one connection object is created and reused

public class DatabaseConnection {

    // ⚠️ Change these to match your MySQL setup
    private static final String URL      = "jdbc:mysql://localhost:3306/student_db";
    private static final String USER     = "root";
    private static final String PASSWORD = "Shahu#9699";   // put your MySQL password here

    private static Connection connection = null;

    // Private constructor — no one can do "new DatabaseConnection()" from outside
    private DatabaseConnection() {}

    // Returns the single shared connection
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Load MySQL JDBC driver
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✔ Database connected successfully.");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("✘ MySQL Driver not found. Add mysql-connector-java.jar to classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("✘ Database connection failed. Check URL, username, and password.");
            e.printStackTrace();
        }
        return connection;
    }

    // Call this at the end of the program
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✔ Database connection closed.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
