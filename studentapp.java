class Student {
    protected String studentId;
    protected String studentName;
    // Parent--- Constructor
    public Student(String studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        System.out.println("Student Registered: " + studentName);
    }
    // Parent
    public void displayStudent() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
    }
}
// Child
class CollegeStudent extends Student {
    protected String course;
    public CollegeStudent(String studentId, String studentName, String course) {
        super(studentId, studentName);
        this.course = course;
        System.out.println("College Student");
    }
    @Override
    public void displayStudent() {
        super.displayStudent();
        System.out.println("Course: " + course);
    }
}
// Grandchild
class FinalYearStudent extends CollegeStudent {
    private String projectTitle;
    public FinalYearStudent(String studentId, String studentName, String course, String projectTitle) {
        super(studentId, studentName, course);
        this.projectTitle = projectTitle;
        System.out.println("Final Year Student");
    }
    @Override
    public void displayStudent() {
        super.displayStudent();
        System.out.println("Project Title: " + projectTitle);
    }
}
// Main
public class studentapp {
    public static void main(String[] args) {
        FinalYearStudent student =
            new FinalYearStudent("S101", "Bhavya", "Data Science", "Power BI Dashboard");
        student.displayStudent();
    }
}
