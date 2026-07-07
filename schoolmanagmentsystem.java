import java.util.*;

// 🔷 Abstract Base Class
abstract class Person {
    protected String name;
    protected int id;

    public Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    abstract void display();
}

// 🎓 Student Class
class Student extends Person {
    String grade;
    double marks;

    Student(String name, int id, String grade, double marks) {
        super(name, id);
        this.grade = grade;
        this.marks = marks;
    }

    void display() {
        System.out.println("Student: " + name + " | ID: " + id +
                " | Grade: " + grade + " | Marks: " + marks);
    }
}

// 👨‍🏫 Teacher Class
class Teacher extends Person {
    String subject;
    int experience;
    private double salary;

    Teacher(String name, int id, String subject, int experience) {
        super(name, id);
        this.subject = subject;
        this.experience = experience;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    void display() {
        System.out.println("Teacher: " + name + " | ID: " + id +
                " | Subject: " + subject +
                " | Experience: " + experience +
                " | Salary: " + salary);
    }
}

// ⚙️ Main System Class
public class schoolmanagmentsystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Teacher> teachers = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== SCHOOL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Teacher");
            System.out.println("3. View Students");
            System.out.println("4. View Teachers");
            System.out.println("5. Search Student");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addTeacher();
                    break;
                case 3:
                    viewStudents();
                    break;
                case 4:
                    viewTeachers();
                    break;
                case 5:
                    searchStudent();
                    break;
                case 6:
                    System.out.println("System Closed");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // ➕ Add Student
    static void addStudent() {
        System.out.print("Name: ");
        String name = sc.next();

        System.out.print("ID: ");
        int id = sc.nextInt();

        System.out.print("Grade: ");
        String grade = sc.next();

        System.out.print("Marks: ");
        double marks = sc.nextDouble();

        students.add(new Student(name, id, grade, marks));
        System.out.println("Student Added Successfully!");
    }

    // ➕ Add Teacher
    static void addTeacher() {
        System.out.print("Name: ");
        String name = sc.next();

        System.out.print("ID: ");
        int id = sc.nextInt();

        System.out.print("Subject: ");
        String subject = sc.next();

        System.out.print("Experience: ");
        int exp = sc.nextInt();

        Teacher t = new Teacher(name, id, subject, exp);

        System.out.print("Salary: ");
        double sal = sc.nextDouble();
        t.setSalary(sal);

        teachers.add(t);
        System.out.println("Teacher Added Successfully!");
    }

    // 👀 View Students
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    // 👀 View Teachers
    static void viewTeachers() {
        if (teachers.isEmpty()) {
            System.out.println("No teachers found.");
            return;
        }

        for (Teacher t : teachers) {
            t.display();
        }
    }

    // 🔍 Search Student
    static void searchStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        for (Student s : students) {
            if (s.id == id) {
                System.out.println("Student Found:");
                s.display();
                return;
            }
        }

        System.out.println("Student not found.");
    }
}