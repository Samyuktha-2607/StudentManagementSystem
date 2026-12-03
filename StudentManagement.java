
import java.util.ArrayList;

public class StudentManagement {

    ArrayList<Student> students = new ArrayList<>();

    void addStudent(Student s) {
        students.add(s);
        System.out.println("Student added successfully.");
    }

    void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student s : students) {
            s.displayDetails();
            System.out.println("----------------");
        }
    }

    void searchStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                System.out.println("Student found!");
                s.displayDetails();
                return;
            }
        }
        System.out.println("Student not found!");
    }
    
    void deleteStudent(int id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).id == id) {
                students.remove(i);
                System.out.println("Student deleted successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }
    void updateStudent(int id, double newMarks) {
        for (Student s : students) {
            if (s.id == id) {
                s.marks = newMarks;
                System.out.println("Student details updated!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

}
