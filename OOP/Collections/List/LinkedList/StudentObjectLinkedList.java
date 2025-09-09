import java.util.LinkedList;

public class StudentObjectLinkedList {
    public static void main(String[] args) {
        LinkedList<String> names = new LinkedList<>();

        // Add 5 names
        names.add("Anindita");
        names.add("Riya");
        names.add("Soham");
        names.add("Arjun");
        names.add("Priya");

        // Add at beginning and end
        names.addFirst("StartName");
        names.addLast("EndName");

        // Remove first and last
        names.removeFirst();
        names.removeLast();

        // Access 3rd element (index 2)
        System.out.println("3rd name: " + names.get(2));

        // Replace 2nd element (index 1)
        names.set(1, "UpdatedName");

        // Display all names
        System.out.println("Final list: " + names);
    }
}
