import javax.swing.JOptionPane;

public class ArithmeticGUI {
    public static void main(String[] args) {
        String input1 = JOptionPane.showInputDialog("Enter first number:");
        String input2 = JOptionPane.showInputDialog("Enter second number:");

        double num1 = Double.parseDouble(input1);
        double num2 = Double.parseDouble(input2);

        String result = "Sum: " + (num1 + num2) +
                        "\nDifference: " + (num1 - num2) +
                        "\nProduct: " + (num1 * num2) +
                        "\nDivision: " + (num1 / num2);

        JOptionPane.showMessageDialog(null, result);
    }
}
