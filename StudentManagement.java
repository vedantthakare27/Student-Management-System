import java.util.*;

class Student {
    String name;
    int rollNo;
    double marks;

    Student(String name, int rollNo, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    void display() {
        System.out.println("Name: " + name + ", Roll No: " + rollNo + ", Marks: " + marks);
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        System.out.println("Enter number of students:");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Enter name, roll number, and marks:");
            String name = sc.next();
            int rollNo = sc.nextInt();
            double marks = sc.nextDouble();
            students.add(new Student(name, rollNo, marks));
        }

        System.out.println("\n--- Student Details ---");
        for (Student s : students) {
            s.display();
        }
    }
}
