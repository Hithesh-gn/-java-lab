// Class 1
class Student {
    String name;
    int age;

    void displayStudent() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
    }
}

// Class 2
class Teacher {
    String name;
    String subject;

    void displayTeacher() {
        System.out.println("Teacher Name: " + name);
        System.out.println("Subject: " + subject);
    }
}

// Class 3
class Course {
    String courseName;

    void displayCourse() {
        System.out.println("Course Name: " + courseName);
    }
}

// Main Class
public class MainProgram{
    public static void main(String[] args) {

        // Object of Student class
        Student s1 = new Student();
        s1.name = "hithesh";
        s1.age = 20;
        s1.displayStudent();

        System.out.println();

        // Object of Teacher class
        Teacher t1 = new Teacher();
        t1.name = "Manisha";
        t1.subject = "Java";
        t1.displayTeacher();

        System.out.println();

        // Object of Course class
        Course c1 = new Course();
        c1.courseName = "Object Oriented Programming";
        c1.displayCourse();
    }
}