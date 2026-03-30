import java.util.ArrayList;

class StudentManager {
    ArrayList<Student> students = new ArrayList<>();

    void addStudent(Student s) {
        students.add(s);
    }

    void viewStudents() {
        for(Student s : students) {
            s.display();
        }
    }

    void searchStudent(int rollNo) {
        for(Student s : students) {
            if(s.rollNo == rollNo) {
                s.display();
                return;
            }
        }
        System.out.println("Student not found");
    }

    void deleteStudent(int rollNo) {
        students.removeIf(s -> s.rollNo == rollNo);
    }
}
