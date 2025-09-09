import java.io.*;
import java.util.*;

class Student {
    int id;
    String name;
    int marks;

    public Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Marks: " + marks;
    }

    public String toFileString() {
        return id + "," + name + "," + marks;
    }
}

public class StudentManagerCLI {
    static List<Student> students = new ArrayList<>();
    static final String FILE_NAME = "students.txt";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadFromFile();

        while (true) {
            System.out.println("\n  MENU:");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Update Student");
            System.out.println("4. Display All");
            System.out.println("5. Show Top Scorer");
            System.out.println("6. Save & Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> removeStudent();
                case 3 -> updateStudent();
                case 4 -> displayAll();
                case 5 -> showTopScorer();
                case 6 -> {
                    saveToFile();
                    System.out.println("💾 Saved. Exiting...");
                    return;
                }
                default -> System.out.println("❌ Invalid choice.");
            }
        }
    }

    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();
        students.add(new Student(id, name, marks));
        System.out.println("  Student added.");
    }

    static void removeStudent() {
        System.out.print("Enter index to remove: ");
        int idx = sc.nextInt();
        if (idx >= 0 && idx < students.size()) {
            students.remove(idx);
            System.out.println("  Student removed.");
        } else {
            System.out.println("❌ Invalid index.");
        }
    }

    static void updateStudent() {
        System.out.print("Enter index to update: ");
        int idx = sc.nextInt();
        sc.nextLine();
        if (idx >= 0 && idx < students.size()) {
            System.out.print("New Name: ");
            String name = sc.nextLine();
            System.out.print("New Marks: ");
            int marks = sc.nextInt();
            Student s = students.get(idx);
            s.name = name;
            s.marks = marks;
            System.out.println("  Student updated.");
        } else {
            System.out.println("  Invalid index.");
        }
    }

    static void displayAll() {
        if (students.isEmpty()) {
            System.out.println("🚫 No students found.");
        } else {
            for (int i = 0; i < students.size(); i++) {
                System.out.println("[" + i + "] " + students.get(i));
            }
        }
    }

    static void showTopScorer() {
        if (students.isEmpty()) {
            System.out.println("🚫 No students to evaluate.");
            return;
        }
        Student top = students.get(0);
        for (Student s : students) {
            if (s.marks > top.marks) {
                top = s;
            }
        }
        System.out.println("🏆 Top Scorer: " + top);
    }

    static void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                writer.write(s.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("  Error saving file.");
        }
    }

    static void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    int marks = Integer.parseInt(parts[2]);
                    students.add(new Student(id, name, marks));
                }
            }
            System.out.println("  Loaded " + students.size() + " students from file.");
        } catch (IOException e) {
            System.out.println("  No previous data found.");
        }
    }
}
