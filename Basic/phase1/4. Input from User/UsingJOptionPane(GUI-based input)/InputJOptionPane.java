import javax.swing.JOptionPane;

public class InputJOptionPane {
    public static void main(String[] args) {
        String name = JOptionPane.showInputDialog("Enter your name:");
        String ageStr = JOptionPane.showInputDialog("Enter your age:");
        int age = Integer.parseInt(ageStr);
        JOptionPane.showMessageDialog(null, "Hello, " + name + ". You are " + age + " years old.");
    }
}
