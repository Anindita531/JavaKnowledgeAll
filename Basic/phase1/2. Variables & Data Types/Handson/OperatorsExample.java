public class OperatorsExample {
    public static void main(String[] args) {
        int a = 15, b = 4;

        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        System.out.println("Is a > b? " + (a > b));
        System.out.println("Is a == b? " + (a == b));

        System.out.println("Logical AND (a > b && b > 0): " + (a > b && b > 0));
        System.out.println("Logical OR (a < b || b > 0): " + (a < b || b > 0));
    }
}
