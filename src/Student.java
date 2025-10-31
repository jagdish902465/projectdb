import java.sql.*;

public class Student {

    // Register a new student
    public void registerStudent(String name, int marks, String course) {
        String query = "INSERT INTO students (name, marks, course) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);
            stmt.setInt(2, marks);
            stmt.setString(3, course);
            stmt.executeUpdate();

            System.out.println("✅ Student registered successfully!");

        } catch (SQLException e) {
            System.out.println("❌ Error registering student!");
            e.printStackTrace();
        }
    }

    // View all students and their admission status
    public void viewStatus() {
        String query = "SELECT * FROM students";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n--- Student Admission Status ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                                   ", Name: " + rs.getString("name") +
                                   ", Marks: " + rs.getInt("marks") +
                                   ", Course: " + rs.getString("course") +
                                   ", Status: " + rs.getString("status"));
            }

        } catch (SQLException e) {
            System.out.println("❌ Error fetching students!");
            e.printStackTrace();
        }
    }
}
