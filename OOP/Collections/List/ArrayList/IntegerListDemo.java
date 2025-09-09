import java.util.ArrayList;

public class IntegerListDemo {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        // Add 5 numbers
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        System.out.println(" Initial List: " + numbers);

        // Insert a number at index 2
        numbers.add(2, 25);
        System.out.println("After inserting 25 at index 2: " + numbers);

        // Remove the 4th element (index 3)
        numbers.remove(3);
        System.out.println(" After removing element at index 3: " + numbers);

        // Replace element at index 0
        numbers.set(0, 99);
        System.out.println("  After replacing index 0 with 99: " + numbers);

        // Check if list contains 40
        if (numbers.contains(40)) {
            System.out.println("  List contains 40");
        } else {
            System.out.println("  List does not contain 40");
        }
    }
}
