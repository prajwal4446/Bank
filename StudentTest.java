import java.util.Scanner;

class Student {
    // private fields (data hiding)
    private int id;
    private String name;
    private int age;
    private double marks;

    // setter methods (to update values)
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Age must be positive.");
        }
    }

    public void setMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Marks must be between 0 and 100.");
        }
    }

    // getter methods (to read values)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getMarks() {
        return marks;
    }
}

public class StudentTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student student = new Student();

        System.out.print("Enter Student ID: ");
        student.setId(sc.nextInt());

        sc.nextLine(); // clear buffer

        System.out.print("Enter Student Name: ");
        student.setName(sc.nextLine());

        System.out.print("Enter Age: ");
        student.setAge(sc.nextInt());

        System.out.print("Enter Marks: ");
        student.setMarks(sc.nextDouble());

        System.out.println("\n--- Student Details ---");
        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Marks: " + student.getMarks());

        sc.close();
    }
}
