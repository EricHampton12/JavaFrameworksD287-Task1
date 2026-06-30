import java.util.Arrays;

public class Student {

    private String studentId;
    private String firstName;
    private String lastName;
    private String email;
    private int age;
    private int[] grades;

    public Student(String studentId, String firstName, String lastName, String email, int age, int [] grades){
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
        this.grades = grades;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public String getEmail(){
        return email;
    }

    public int getAge(){
        return age;
    }

    public int[] getGrades(){
        return grades;
    }
}


