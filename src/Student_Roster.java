import java.util.ArrayList;

// B3 Requirement
public class Student_Roster{
    private ArrayList<Student> classRosterArrayList = new ArrayList<>();

    // B3-A Requirement
    public void add(String studentId, String firstName, String lastName, String email, int age, int grade1, int grade2, int grade3) {
        int[] grades = {grade1, grade2, grade3};
        Student newStudent = new Student(studentId, firstName, lastName, email, age, grades);
        classRosterArrayList.add(newStudent);
    }
}
