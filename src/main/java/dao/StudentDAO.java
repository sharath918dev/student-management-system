package dao;
import database.Database;
import model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class StudentDAO {
    public boolean addStudent(Student student) {
    String sql = "INSERT INTO students (name, email, age, course) VALUES (?, ?, ?, ?)";

    try (Connection conn = Database.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, student.getName());
        stmt.setString(2, student.getEmail());
        stmt.setInt(3, student.getAge());
        stmt.setString(4, student.getCourse());

        int rows = stmt.executeUpdate();

        return rows == 1;

    } catch (SQLException e) {

        if (e.getErrorCode() == 1062) {
            return false;
        }

        System.out.println("Database error: " + e.getMessage());
        return false;
    }
}
    //read
    public List<Student> getAllStudents() {

    List<Student> students = new ArrayList<>();

    String sql = "SELECT * FROM students";

    try (
        Connection conn = Database.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery()
    ) {
        while (rs.next()) {

            Student student = new Student(
                rs.getInt("student_id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getInt("age"),
                rs.getString("course")
            );

            students.add(student);
        }

    } catch (SQLException e) {
        System.out.println("Error retrieving students: " + e.getMessage());
    }

    return students;
}
  public List<Student> searchStudent(String keyword) {

    List<Student> students = new ArrayList<>();

    String sql = "SELECT student_id, name, email, age, course " +
                 "FROM students " +
                 "WHERE name LIKE ? OR email LIKE ? OR course LIKE ?";

    try (
        Connection conn = Database.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)
    ) {

        String search = "%" + keyword + "%";

        stmt.setString(1, search);
        stmt.setString(2, search);
        stmt.setString(3, search);

        try (ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Student student = new Student(
                    rs.getInt("student_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getInt("age"),
                    rs.getString("course")
                );

                students.add(student);
            }
        }

    } catch (SQLException e) {
        System.out.println("Error searching students: " + e.getMessage());
    }

    return students;
}
    public boolean emailExistsForOtherStudent(String email, int studentId) {

    String sql = "SELECT student_id FROM students WHERE email = ? AND student_id != ?";

    try (Connection conn = Database.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, email);
        stmt.setInt(2, studentId);

        try (ResultSet rs = stmt.executeQuery()) {
            return rs.next();
        }

    } catch (SQLException e) {
        System.out.println("Database error: " + e.getMessage());
        return false;
    }
}
    // UPDATE
public boolean updateStudent(Student student) {

    String sql = "UPDATE students SET name = ?, email = ?, age = ?, course = ? WHERE student_id = ?";

    try (
        Connection conn = Database.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)
    ) {

        stmt.setString(1, student.getName());
        stmt.setString(2, student.getEmail());
        stmt.setInt(3, student.getAge());
        stmt.setString(4, student.getCourse());
        stmt.setInt(5, student.getId());

        int rows = stmt.executeUpdate();

        return rows > 0;

    } catch (SQLException e) {
        System.out.println("Error updating student: " + e.getMessage());
        return false;
    }
}
    // DELETE
    public boolean deleteStudent(int studentId) {

    String sql = "DELETE FROM students WHERE student_id = ?";

    try (
        Connection conn = Database.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)
    ) {

        stmt.setInt(1, studentId);

        int rows = stmt.executeUpdate();

        return rows > 0;

    } catch (SQLException e) {
        System.out.println("Error deleting student: " + e.getMessage());
        return false;
    }
}
}
