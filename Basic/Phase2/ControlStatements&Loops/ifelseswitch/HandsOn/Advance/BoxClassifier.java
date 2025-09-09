import java.util.Scanner;

public class BoxClassifier {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length: ");
        int l = sc.nextInt();
        System.out.print("Enter breadth: ");
        int b = sc.nextInt();
        System.out.print("Enter height: ");
        int h = sc.nextInt();

        if (l == b && b == h)
            System.out.println("It's a Cube");
        else if (l == b || b == h || l == h)
            System.out.println("It's a Square Prism");
        else
            System.out.println("It's a Rectangular Prism");
    }
}
