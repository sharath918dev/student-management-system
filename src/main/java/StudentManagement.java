import model.Student;
import service.StudentService;
import java.util.List;
import java.util.Scanner;

public class StudentManagement {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            displayMenu();

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    updateStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;
                case 5:
                    searchStudent();
                    break;
                case 6:
                    running = false;
                    System.out.println("Exiting Student Management System...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("================================");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Search Student");
        System.out.println("6. Exit");
        System.out.println("================================");
    }

    private static void addStudent() {

        System.out.println("\n--- Add Student ---");

        String name = readRequired("Name: ");

        String email = readEmail("Email: ");

        int age = readAge("Age: ");

        String course = readRequired("Course: ");

        Student student = new Student(name, email, age, course);

        boolean added = studentService.addStudent(student);

if (added) {
    System.out.println("Student added successfully.");
} else {
    System.out.println("Email already exists. Please use a different email.");
}
    }

    private static void viewStudents() {

    System.out.println("\n==================== STUDENT LIST ====================");

    List<Student> students = studentService.getAllStudents();

    if (students.isEmpty()) {
        System.out.println("No students found.");
        return;
    }

    System.out.printf("%-5s %-20s %-30s %-5s %-15s%n",
            "ID", "NAME", "EMAIL", "AGE", "COURSE");

    System.out.println("--------------------------------------------------------------------------");

    for (Student student : students) {
        System.out.printf("%-5d %-20s %-30s %-5d %-15s%n",
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getAge(),
                student.getCourse());
    }

    System.out.println("--------------------------------------------------------------------------");
}

    private static void updateStudent() {

    System.out.println("\n--- Update Student ---");

    int id = readInt("Enter student ID: ");

    String name = readRequired("New name: ");

    String email = readEmail("New email: ");

    int age = readAge("New age: ");

    String course = readRequired("New course: ");

    if (studentService.emailExistsForOtherStudent(email, id)) {
        System.out.println("Email already belongs to another student.");
        return;
    }

    Student student = new Student(
            id,
            name,
            email,
            age,
            course
    );

    boolean updated = studentService.updateStudent(student);

    if (updated) {
        System.out.println("Student updated successfully.");
    } else {
        System.out.println("Student ID not found.");
    }
}

    private static void deleteStudent() {

    System.out.println("\n--- Delete Student ---");

    int id = readInt("Enter student ID: ");

    System.out.print(
            "Are you sure you want to delete student "
                    + id + "? (Y/N): "
    );

    String confirmation = scanner.nextLine().trim();

    if (confirmation.equalsIgnoreCase("Y")) {

        boolean deleted = studentService.deleteStudent(id);

        if (deleted) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student ID not found.");
        }

    } else {
        System.out.println("Delete cancelled.");
    }
}

    private static void searchStudent() {

    System.out.println("\n--- Search Student ---");
    System.out.println("You can search by name, email, or course.");

    String keyword = scanner.nextLine().trim();

    if (keyword.isEmpty()) {
        System.out.println("Search keyword cannot be empty.");
        return;
    }

    List<Student> students = studentService.searchStudent(keyword);

    if (students.isEmpty()) {
        System.out.println("No students found.");
        return;
    }

    System.out.println("\n==================== SEARCH RESULTS ====================");

    System.out.printf(
            "%-5s %-20s %-30s %-5s %-15s%n",
            "ID", "NAME", "EMAIL", "AGE", "COURSE"
    );

    System.out.println(
            "--------------------------------------------------------------------------"
    );

    for (Student student : students) {

        System.out.printf(
                "%-5d %-20s %-30s %-5d %-15s%n",
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getAge(),
                student.getCourse()
        );
    }

    System.out.println(
            "--------------------------------------------------------------------------"
    );
}

private static int readAge(String message) {

    while (true) {
        try {
            System.out.print(message);

            int age = Integer.parseInt(scanner.nextLine());

            if (age < 1 || age > 120) {
                System.out.println("Age must be between 1 and 120.");
                continue;
            }

            return age;

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid age.");
        }
    }
}
    private static int readInt(String message) {

        while (true) {
            try {
                System.out.print(message);

                return Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readEmail(String message) {

        while (true) {
            System.out.print(message);

            String email = scanner.nextLine();

            if (!email.contains("@") || !email.contains(".")) {
                System.out.println("Please enter a valid email address.");
                continue;
            }

            return email;
        }
    }
    private static String readRequired(String message) {

    while (true) {
        System.out.print(message);
        String value = scanner.nextLine().trim();

        if (!value.isEmpty()) {
            return value;
        }

        System.out.println("This field cannot be empty.");
    }
}

}