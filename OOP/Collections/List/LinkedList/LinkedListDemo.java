import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> cars = new LinkedList<>();

        // Adding elements
        cars.add("Toyota");
        cars.add("Honda");
        cars.add("BMW");

        // Display elements
        System.out.println("Cars: " + cars);

        // Add element at first and last
        cars.addFirst("Mercedes");
        cars.addLast("Audi");
        System.out.println("After addFirst and addLast: " + cars);

        // Remove elements
        cars.removeFirst(); // removes Mercedes
        cars.removeLast();  // removes Audi
        System.out.println("After removing first and last: " + cars);

        // Access elements
        System.out.println("First car: " + cars.getFirst());
        System.out.println("Last car: " + cars.getLast());
	  // Insert at specific position (index 1)
        cars.add(1, "Mercedes"); // Index starts at 0
        System.out.println("After insertion at index 1: " + cars);
        // Iterate using for-each
		// Remove element at index 2
	cars.remove(2); 
	System.out.println("After removing index 2: " + cars);

	// Replace element at index 1
	cars.set(1, "Audi"); 
	System.out.println("After replacing index 1: " + cars);
	//position based 
	System.out.println("Element at index 0: " + cars.get(0)); // Toyota
	System.out.println("Element at index 2: " + cars.get(2)); // BMW

        System.out.println("All cars:");

        for (String car : cars) {
            System.out.print(car+"->");
        }
    }
}
