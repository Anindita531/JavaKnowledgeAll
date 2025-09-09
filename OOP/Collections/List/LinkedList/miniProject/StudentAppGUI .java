import javax.swing.*;
import java.io.*;
import java.util.*;
class Student {
    private int id;
    private String name;
    private int marks;

    public Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getMarks() { return marks; }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) this.name = name;
    }

    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) this.marks = marks;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Marks: " + marks;
    }

    public String toFileString() {
        return id + "," + name + "," + marks;
    }

    public static Student fromFileString(String line) {
        String[] parts = line.split(",");
        return new Student(Integer.parseInt(parts[0]), parts[1], Integer.parseInt(parts[2]));
    }

}


class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();
    private final String FILE_NAME = "students.txt";

    public void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                students.add(Student.fromFileString(line));
            }
        } catch (IOException e) {
            System.out.println("⚠️ No previous data found.");
        }
    }

    public void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("❌ Error saving file.");
        }
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public boolean removeById(int id) {
        return students.removeIf(s -> s.getId() == id);
    }

    public Student searchByName(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) return s;
        }
        return null;
    }

    public void sortByMarks() {
        students.sort(Comparator.comparingInt(Student::getMarks).reversed());
    }

    public ArrayList<Student> getAll() {
        return students;
    }

    public Student getTopScorer() {
        return students.stream().max(Comparator.comparingInt(Student::getMarks)).orElse(null);
    }
}


public class StudentAppGUI {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        manager.loadFromFile();

        boolean running = true;
        while (running) {
            String[] options = {"Add", "Remove", "Search", "Sort", "Display", "Top Scorer", "Save & Exit"};
            int choice = JOptionPane.showOptionDialog(null, "📋 Student Manager", "Menu",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

            switch (choice) {
                case 0 -> {
                    int id = Integer.parseInt(JOptionPane.showInputDialog("Enter ID:"));
                    String name = JOptionPane.showInputDialog("Enter Name:");
                    int marks = Integer.parseInt(JOptionPane.showInputDialog("Enter Marks:"));
                    manager.addStudent(new Student(id, name, marks));
                    JOptionPane.showMessageDialog(null, "✅ Student added.");
                }
                case 1 -> {
                    int id = Integer.parseInt(JOptionPane.showInputDialog("Enter ID to remove:"));
                    boolean removed = manager.removeById(id);
                    JOptionPane.showMessageDialog(null, removed ? "✅ Removed." : "❌ Not found.");
                }
                case 2 -> {
                    String name = JOptionPane.showInputDialog("Enter name to search:");
                    Student s = manager.searchByName(name);
                    JOptionPane.showMessageDialog(null, s != null ? s.toString() : "❌ Not found.");
                }
                case 3 -> {
                    manager.sortByMarks();
                    JOptionPane.showMessageDialog(null, "🔢 Sorted by marks.");
                }
                case 4 -> {
                    StringBuilder sb = new StringBuilder();
                    for (Student s : manager.getAll()) sb.append(s).append("\n");
                    JOptionPane.showMessageDialog(null, sb.length() > 0 ? sb.toString() : "🚫 No students.");
                }
                case 5 -> {
                    Student top = manager.getTopScorer();
                    JOptionPane.showMessageDialog(null, top != null ? "🏆 Top Scorer:\n" + top : "🚫 No students.");
                }
                case 6 -> {
                    manager.saveToFile();
                    JOptionPane.showMessageDialog(null, "Saved. Exiting...");
                    running = false;
                }
                default -> running = false;
            }
        }
    }
}
