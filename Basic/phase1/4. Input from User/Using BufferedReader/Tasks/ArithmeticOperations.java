import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ArithmeticOperations {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter first number: ");
        double num1 = Double.parseDouble(reader.readLine());

        System.out.print("Enter second number: ");
        double num2 = Double.parseDouble(reader.readLine());

        System.out.println("Sum: " + (num1 + num2));
        System.out.println("Difference: " + (num1 - num2));
        System.out.println("Product: " + (num1 * num2));
        System.out.println("Division: " + (num1 / num2));
    }
}
