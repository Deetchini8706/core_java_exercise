import java.sql.*;

public class exercise_32 {
    private static final String URL      = "jdbc:mysql://localhost:3306/school";
    private static final String USER     = "root";
    private static final String PASSWORD = "your_password";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void insertStudent(String name, String grade) {
        String sql = "INSERT INTO students (name, grade) VALUES (?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setString(2, grade);
            int rows = pstmt.executeUpdate();
            System.out.println(rows + " student(s) inserted: " + name);

        } catch (SQLException e) {
            System.out.println("Insert error: " + e.getMessage());
        }
    }

    public void updateStudentGrade(int id, String newGrade) {
        String sql = "UPDATE students SET grade = ? WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, newGrade);
            pstmt.setInt(2, id);
            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Student ID " + id + " updated to grade: " + newGrade);
            } else {
                System.out.println("No student found with ID: " + id);
            }

        } catch (SQLException e) {
            System.out.println("Update error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        exercise_32 dao = new exercise_32();
        dao.insertStudent("Diana", "B");
        dao.insertStudent("Evan", "A");
        dao.updateStudentGrade(1, "A+");
    }
}