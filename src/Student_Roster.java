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

    public void remove(String studentId) {
        for (int i = 0; i < classRosterArrayList.size(); i++) {
            if (classRosterArrayList.get(i).getStudentId().equals(studentId)) {
                classRosterArrayList.remove(i);
                return;
            }
        }
        System.out.println("Student with ID " + studentId + " was not found.");
    }

    public void print_all() {
        for (int i = 0; i < classRosterArrayList.size(); i++) {
            classRosterArrayList.get(i).print();
        }
    }

    public void print_average_grade(String studentId) {
        for (int i = 0; i < classRosterArrayList.size(); i++) {
            Student student = classRosterArrayList.get(i);
            if (student.getStudentId().equals(studentId)) {
                int[] grades = student.getGrades();
                int sum = 0;
                for (int grade : grades) {
                    sum += grade;
                }

                double average = (double) sum / grades.length;
                System.out.println("Student " + studentId + " average grade: " + String.format("%.2f", average)); // I wanted to add this format call here to make the average grades look a little cleaner.
                return;
            }
        }
        System.out.println("Student with ID " + studentId + " was not found.");
    }

    public void print_invalid_emails() {
        for (int i = 0; i < classRosterArrayList.size(); i++) {
            Student student = classRosterArrayList.get(i);
            String email = student.getEmail();
            boolean hasAtSign = email.contains("@");
            boolean hasPeriod = email.contains(".");
            boolean hasSpace = email.contains(" ");

            if (!hasAtSign || !hasPeriod || hasSpace) {
                System.out.println("Invalid email: " + email);
            }
        }
    }
}
