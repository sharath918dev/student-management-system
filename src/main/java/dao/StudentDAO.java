package dao;

import database.Database;
import exception.DatabaseException;
import exception.DuplicateEmailException;
import exception.StudentNotFoundException;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // CREATE
    public boolean addStudent(Student student) {

        String sql = """
                INSERT INTO students (name, email, age, course)
                VALUES (?, ?, ?, ?)
                """;

        try (
                Connection conn = Database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, student.getName());
            stmt.setString(2, student.getEmail());
            stmt.setInt(3, student.getAge());
            stmt.setString(4, student.getCourse());

            return stmt.executeUpdate() == 1;

        } catch (SQLIntegrityConstraintViolationException e) {

            if (e.getErrorCode() == 1062) {
                throw new DuplicateEmailException(
                        "Email already exists: " + student.getEmail()
                );
            }

            throw new DatabaseException(
                    "Database constraint violation while adding student.",
                    e
            );

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to add student.",
                    e
            );
        }
    }


    // READ
    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        String sql = """
                SELECT student_id, name, email, age, course
                FROM students
                ORDER BY student_id
                """;

        try (
                Connection conn = Database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {

                students.add(mapStudent(rs));
            }

            return students;

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to retrieve students.",
                    e
            );
        }
    }


    // SEARCH
    public List<Student> searchStudent(String keyword) {

        List<Student> students = new ArrayList<>();

        String sql = """
                SELECT student_id, name, email, age, course
                FROM students
                WHERE name LIKE ?
                   OR email LIKE ?
                   OR course LIKE ?
                ORDER BY student_id
                """;

        try (
                Connection conn = Database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            String search = "%" + keyword.trim() + "%";

            stmt.setString(1, search);
            stmt.setString(2, search);
            stmt.setString(3, search);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {
                    students.add(mapStudent(rs));
                }
            }

            return students;

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to search students.",
                    e
            );
        }
    }


    // CHECK DUPLICATE EMAIL
    public boolean emailExistsForOtherStudent(
            String email,
            int studentId
    ) {

        String sql = """
                SELECT student_id
                FROM students
                WHERE email = ?
                  AND student_id != ?
                """;

        try (
                Connection conn = Database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, email);
            stmt.setInt(2, studentId);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to check email availability.",
                    e
            );
        }
    }


    // UPDATE
    public void updateStudent(Student student) {

        String sql = """
                UPDATE students
                SET name = ?, email = ?, age = ?, course = ?
                WHERE student_id = ?
                """;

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

            if (rows == 0) {
                throw new StudentNotFoundException(
                        "Student with ID "
                                + student.getId()
                                + " was not found."
                );
            }

        } catch (StudentNotFoundException e) {

            throw e;

        } catch (SQLIntegrityConstraintViolationException e) {

            if (e.getErrorCode() == 1062) {
                throw new DuplicateEmailException(
                        "Email already exists: " + student.getEmail()
                );
            }

            throw new DatabaseException(
                    "Database constraint violation while updating student.",
                    e
            );

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to update student.",
                    e
            );
        }
    }


    // DELETE
    public void deleteStudent(int studentId) {

        String sql = "DELETE FROM students WHERE student_id = ?";

        try (
                Connection conn = Database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, studentId);

            int rows = stmt.executeUpdate();

            if (rows == 0) {
                throw new StudentNotFoundException(
                        "Student with ID "
                                + studentId
                                + " was not found."
                );
            }

        } catch (StudentNotFoundException e) {

            throw e;

        } catch (SQLException e) {

            throw new DatabaseException(
                    "Failed to delete student.",
                    e
            );
        }
    }


    // CONVERT DATABASE ROW TO STUDENT OBJECT
    private Student mapStudent(ResultSet rs) throws SQLException {

        return new Student(
                rs.getInt("student_id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getInt("age"),
                rs.getString("course")
        );
    }
}