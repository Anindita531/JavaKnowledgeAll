import javax.swing.JOptionPane;

public class CircleGUI {
    public static void main(String[] args) {
        String input = JOptionPane.showInputDialog("Enter radius of the circle:");
        double radius = Double.parseDouble(input);

        double area = Math.PI * radius * radius;
        double circumference = 2 * Math.PI * radius;

        String result = "Area: " + area + "\nCircumference: " + circumference;
        JOptionPane.showMessageDialog(null, result);
    }
}
