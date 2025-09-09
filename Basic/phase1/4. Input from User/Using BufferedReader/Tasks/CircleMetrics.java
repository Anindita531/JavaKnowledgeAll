import java.io.BufferedReader;
import java.io.InputStreamReader;

public class CircleMetrics {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter radius of the circle: ");
        double radius = Double.parseDouble(reader.readLine());

        double area = Math.PI * radius * radius;
        double circumference = 2 * Math.PI * radius;

        System.out.println("Area: " + area);
        System.out.println("Circumference: " + circumference);
    }
}
