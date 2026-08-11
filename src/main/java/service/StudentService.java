package service;

import dao.StudentDAO;
import exception.DuplicateEmailException;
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


    public List<Student> searchStudent(String keyword) {

        return studentDAO.searchStudent(keyword);
    }


    public void updateStudent(Student student) {

        if (studentDAO.emailExistsForOtherStudent(
                student.getEmail(),
                student.getId()
        )) {

            throw new DuplicateEmailException(
                    "Email already belongs to another student."
            );
        }

        studentDAO.updateStudent(student);
    }


    public void deleteStudent(int studentId) {

        studentDAO.deleteStudent(studentId);
    }


    public boolean emailExistsForOtherStudent(
            String email,
            int studentId
    ) {

        return studentDAO.emailExistsForOtherStudent(
                email,
                studentId
        );
    }
}