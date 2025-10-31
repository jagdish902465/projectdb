import java.sql.*;

public class Admin {

    // Allocate students to courses based on marks vs cutoff
    public void allocateCourses() {
        String query = "UPDATE students s JOIN courses c ON s.course = c.course_name " +
                       "SET s.status = 'Admitted' WHERE s.marks >= c.cutoff";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            int updatedRows = stmt.executeUpdate(query);
            System.out.println("✅ " + updatedRows + " students admitted successfully.");

        } catch (SQLException e) {
            System.out.println("❌ Error allocating courses!");
            e.printStackTrace();
        }
    }

    // View all student data
    public void viewAllStudents() {
        String query = "SELECT * FROM students";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n--- All Students ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                                   ", Name: " + rs.getString("name") +
                                   ", Marks: " + rs.getInt("marks") +
                                   ", Course: " + rs.getString("course") +
                                   ", Status: " + rs.getString("status"));
            }

        } catch (SQLException e) {
            System.out.println("❌ Error fetching student data!");
            e.printStackTrace();
        }
    }

    // View available courses and cutoff
    public void viewCourses() {
        String query = "SELECT * FROM courses";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("\n--- Available Courses ---");
            while (rs.next()) {
                System.out.println("Course: " + rs.getString("course_name") +
                                   ", Cutoff Marks: " + rs.getInt("cutoff"));
            }

        } catch (SQLException e) {
            System.out.println("❌ Error fetching courses!");
            e.printStackTrace();
        }
    }
}
