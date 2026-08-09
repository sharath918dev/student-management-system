package service;

import dao.StudentDAO;
import model.Student;

import java.util.List;

public class StudentService {

    private final StudentDAO studentDAO;

    public StudentService() {
        this.studentDAO = new StudentDAO();
    }
    public StudentService(StudentDAO studentDAO) {
    this.studentDAO = studentDAO;
}
    public boolean addStudent(Student student) {
        return studentDAO.addStudent(student);
    }

    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    public void updateStudent(Student student) {
        studentDAO.updateStudent(student);
    }

    public void deleteStudent(int studentId) {
        studentDAO.deleteStudent(studentId);
    }

    public void searchStudent(String keyword) {
        studentDAO.searchStudent(keyword);
    }

    public boolean emailExistsForOtherStudent(String email, int studentId) {
        return studentDAO.emailExistsForOtherStudent(email, studentId);
    }
}