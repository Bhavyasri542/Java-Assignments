interface Gradable {
    void calculateGrade();
}

class Student implements Gradable {
    int marks;

    Student(int marks) {
        this.marks = marks;
    }

    public void calculateGrade() {
        if (marks >= 90)
            System.out.println("Grade A");
        else if (marks >= 75)
            System.out.println("Grade B");
        else if (marks >= 50)
            System.out.println("Grade C");
        else
            System.out.println("Fail");
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student(85);
        s.calculateGrade();
    }
}class Person {
    void introduce() {
        System.out.println("I am a Person");
    }
}

class Student extends Person {
    void introduce() {
        System.out.println("I am a Student");
    }
}

class Teacher extends Person {
    void introduce() {
        System.out.println("I am a Teacher");
    }
}

public class S {
    public static void main(String[] args) {

        Person[] people = new Person[2];

        people[0] = new Student();
        people[1] = new Teacher();

        for (Person p : people) {
            p.introduce();
        }
    }
}