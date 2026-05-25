import java.sql.*;

public class exercise_31 {
    static final String URL      = "jdbc:mysql://localhost:3306/school";
    static final String USER     = "root";
    static final String PASSWORD = "your_password";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Connected to database successfully!");

            String query = "SELECT id, name, grade FROM students";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs   = stmt.executeQuery(query)) {

                System.out.printf("%-5s %-20s %-5s%n", "ID", "Name", "Grade");
                System.out.println("-".repeat(35));

                while (rs.next()) {
                    int    id    = rs.getInt("id");
                    String name  = rs.getString("name");
                    String grade = rs.getString("grade");
                    System.out.printf("%-5d %-20s %-5s%n", id, name, grade);
                }
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}