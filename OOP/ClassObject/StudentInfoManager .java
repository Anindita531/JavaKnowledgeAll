import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private int roll;
    private int marks;

    public Student(String name, int roll, int marks) {
        this.name = name;
        this.roll = roll;
        this.marks = marks;
    }

    public void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
        System.out.println("Marks: " + marks);
        System.out.println("-------------------");
    }
}

public class StudentInfoManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("How many students do you want to enter? ");
        int count = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < count; i++) {
            System.out.println("Enter details for Student " + (i + 1) + ":");

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Roll Number: ");
            int roll = sc.nextInt();

            System.out.print("Marks: ");
            int marks = sc.nextInt();
            sc.nextLine(); // consume newline

            students.add(new Student(name, roll, marks));
        }

        System.out.println("\n📋 All Student Information:");
        for (Student s : students) {
            s.showDetails();
        }

        sc.close();
    }
}
