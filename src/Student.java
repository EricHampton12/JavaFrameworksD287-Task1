import java.util.Arrays;
// B1 and BC-2 Requirement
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
    // B2-A Requirement (Getters)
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
    // Setters
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public void setAge(int age){
        this.age = age;
    }

    public void setGrades(int[] grades){
        this.grades = grades;
    }

    public void print() {
        System.out.println(getStudentId() + "\t" +
                "First Name: " + getFirstName() + "\t" +
                "Last Name: " + getLastName() + "\t" +
                "Email: " + getEmail() + "\t" +
                "Age: " + getAge() + "\t" +
                "Grades: " + Arrays.toString(getGrades())
                );
      }
}


