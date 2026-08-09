package service;

import dao.StudentDAO;
import model.Student;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StudentServiceTest {

    private StudentDAO studentDAO;
    private StudentService studentService;

    @BeforeEach
    void setUp() {
        studentDAO = mock(StudentDAO.class);
        studentService = new StudentService(studentDAO);
    }

    @Test
    void addStudent_shouldReturnTrue_whenDAOAddsStudent() {

        Student student = new Student(
                1,
                "Rahul",
                "rahul@gmail.com",
                22,
                "MCA"
        );

        when(studentDAO.addStudent(student)).thenReturn(true);

        boolean result = studentService.addStudent(student);

        assertTrue(result);

        verify(studentDAO).addStudent(student);
    }

    @Test
    void addStudent_shouldReturnFalse_whenDAOFailsToAddStudent() {

        Student student = new Student(
                1,
                "Rahul",
                "rahul@gmail.com",
                22,
                "MCA"
        );

        when(studentDAO.addStudent(student)).thenReturn(false);

        boolean result = studentService.addStudent(student);

        assertFalse(result);

        verify(studentDAO).addStudent(student);
    }

    @Test
    void getAllStudents_shouldReturnStudentsFromDAO() {

        Student student1 = new Student(
                1,
                "Rahul",
                "rahul@gmail.com",
                22,
                "MCA"
        );

        Student student2 = new Student(
                2,
                "Arun",
                "arun@gmail.com",
                23,
                "MCA"
        );

        List<Student> students = List.of(student1, student2);

        when(studentDAO.getAllStudents()).thenReturn(students);

        List<Student> result = studentService.getAllStudents();

        assertEquals(2, result.size());
        assertEquals(students, result);

        verify(studentDAO).getAllStudents();
    }

    @Test
    void emailExistsForOtherStudent_shouldReturnTrue_whenEmailExists() {

        String email = "rahul@gmail.com";
        int studentId = 2;

        when(studentDAO.emailExistsForOtherStudent(email, studentId))
                .thenReturn(true);

        boolean result =
                studentService.emailExistsForOtherStudent(email, studentId);

        assertTrue(result);

        verify(studentDAO)
                .emailExistsForOtherStudent(email, studentId);
    }

    @Test
    void emailExistsForOtherStudent_shouldReturnFalse_whenEmailDoesNotExist() {

        String email = "new@gmail.com";
        int studentId = 2;

        when(studentDAO.emailExistsForOtherStudent(email, studentId))
                .thenReturn(false);

        boolean result =
                studentService.emailExistsForOtherStudent(email, studentId);

        assertFalse(result);

        verify(studentDAO)
                .emailExistsForOtherStudent(email, studentId);
    }
}