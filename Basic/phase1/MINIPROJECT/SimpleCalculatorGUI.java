import javax.swing.JOptionPane;

public class SimpleCalculatorGUI {
    public static void main(String[] args) {
        double num1 = Double.parseDouble(JOptionPane.showInputDialog("Enter first number:"));
        double num2 = Double.parseDouble(JOptionPane.showInputDialog("Enter second number:"));
        char op = JOptionPane.showInputDialog("Enter operation (+, -, *, /):").charAt(0);

        double result = 0;
        if (op == '+') result = num1 + num2;
        else if (op == '-') result = num1 - num2;
        else if (op == '*') result = num1 * num2;
        else if (op == '/') result = num1 / num2;
        else JOptionPane.showMessageDialog(null, "Invalid operation");

        JOptionPane.showMessageDialog(null, "Result: " + result);
    }
}
