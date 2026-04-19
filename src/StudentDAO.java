import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// DAO = Data Access Object
// ABSTRACTION: all database logic lives here. Main.java doesn't touch SQL at all.

public class StudentDAO {

    private Connection conn;

    public StudentDAO() {
        this.conn = DatabaseConnection.getConnection();
    }

    // ─────────────────────────────────────────
    // CREATE — Add a new student
    // ─────────────────────────────────────────
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO students (name, roll_number, branch, marks) VALUES (?, ?, ?, ?)";
        try {
            // PreparedStatement prevents SQL injection
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, student.getName());
            ps.setString(2, student.getRollNumber());
            ps.setString(3, student.getBranch());
            ps.setDouble(4, student.getMarks());

            int rowsInserted = ps.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            System.out.println("✘ Error adding student: " + e.getMessage());
            return false;
        }
    }

    // ─────────────────────────────────────────
    // READ — Get all students
    // ─────────────────────────────────────────
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY id";
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("roll_number"),
                    rs.getString("branch"),
                    rs.getDouble("marks")
                );
                students.add(s);
            }
        } catch (SQLException e) {
            System.out.println("✘ Error fetching students: " + e.getMessage());
        }
        return students;
    }

    // ─────────────────────────────────────────
    // READ — Search student by roll number
    // ─────────────────────────────────────────
    public Student getStudentByRoll(String rollNumber) {
        String sql = "SELECT * FROM students WHERE roll_number = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, rollNumber);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("roll_number"),
                    rs.getString("branch"),
                    rs.getDouble("marks")
                );
            }
        } catch (SQLException e) {
            System.out.println("✘ Error searching student: " + e.getMessage());
        }
        return null; // not found
    }

    // ─────────────────────────────────────────
    // UPDATE — Update marks and branch by roll number
    // ─────────────────────────────────────────
    public boolean updateStudent(String rollNumber, String newBranch, double newMarks) {
        String sql = "UPDATE students SET branch = ?, marks = ? WHERE roll_number = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, newBranch);
            ps.setDouble(2, newMarks);
            ps.setString(3, rollNumber);

            int rowsUpdated = ps.executeUpdate();
            return rowsUpdated > 0;

        } catch (SQLException e) {
            System.out.println("✘ Error updating student: " + e.getMessage());
            return false;
        }
    }

    // ─────────────────────────────────────────
    // DELETE — Remove student by roll number
    // ─────────────────────────────────────────
    public boolean deleteStudent(String rollNumber) {
        String sql = "DELETE FROM students WHERE roll_number = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, rollNumber);

            int rowsDeleted = ps.executeUpdate();
            return rowsDeleted > 0;

        } catch (SQLException e) {
            System.out.println("✘ Error deleting student: " + e.getMessage());
            return false;
        }
    }
}
