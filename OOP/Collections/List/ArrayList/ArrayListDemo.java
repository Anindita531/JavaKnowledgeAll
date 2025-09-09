import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<>();
        cars.add("Toyota");
        cars.add("Honda");
        cars.add("BMW");
        System.out.println("Original ArrayList: " + cars);
        cars.remove("Honda");
        System.out.println("After removing Honda: " + cars);
        cars.add(1, "Mercedes");
        System.out.println("After adding Mercedes at index 1: " + cars);
        System.out.println("Size of ArrayList: " + cars.size());
        for (String car : cars) {
            System.out.println(car);
        }
        System.out.println("Is ArrayList empty? " + cars.isEmpty());
        System.out.println("Does ArrayList contain BMW? " + cars.contains("BMW"));
        cars.clear();
        System.out.println("After clearing ArrayList: " + cars);
        System.out.println("Is ArrayList empty after clearing? " + cars.isEmpty());
        System.out.println("Final size of ArrayList: " + cars.size());
        cars.add("Audi");
        cars.add("Tesla");
        cars.add("BMW");
        cars.add("Mercedes");   
        System.out.println("After adding Audi, Tesla, BMW, and Mercedes: " + cars);
        System.out.println("Size of ArrayList after adding more cars: " + cars.size());
        cars.add("Toyota");
        cars.add("Honda");
        cars.add("Audi");
        cars.add("Tesla");
        cars.add("BMW");
        cars.add("Mercedes");
        
        System.out.println("After adding Audi: " + cars);   
        cars.set(0, "Tesla");
        System.out.println("After setting Tesla at index 0: " + cars);
        System.out.println("Final size of ArrayList after modifications: " + cars.size());
        System.out.println("Final ArrayList: " + cars);
        System.out.println("Iterating through ArrayList:");
        for (String car : cars) {   
            System.out.println(car);
        }       
        System.out.println("Final ArrayList in reverse order:");
        for (int i = cars.size() - 1; i >= 0; i--) {
            System.out.println(cars.get(i));
        }   
        System.out.println("Final ArrayList after all operations: " + cars);
        System.out.println("Final size of ArrayList after all operations: " + cars.size());
        System.out.println("Final ArrayList is empty? " + cars.isEmpty());
        System.out.println("Final ArrayList contains Audi? " + cars.contains("Audi"));
        System.out.println("Final ArrayList contains Tesla? " + cars.contains("Tesla"));
        System.out.println("Final ArrayList contains BMW? " + cars.contains("BMW"));
        System.out.println("Final ArrayList contains Mercedes? " + cars.contains("Mercedes"));
        System.out.println("Final ArrayList contains Toyota? " + cars.contains("Toyota"));
        System.out.println("Final ArrayList contains Honda? " + cars.contains("Honda"));    
        System.out.println("Final ArrayList contains empty string? " + cars.contains(""));
        System.out.println("Final ArrayList contains null? " + cars.contains(null));    
        System.out.println("Final ArrayList contains 'Audi' at index 0? " + cars.get(0).equals("Audi"));
        System.out.println("Final ArrayList contains 'Tesla' at index 0? " + cars.get(0).equals("Tesla"));
        System.out.println("Final ArrayList contains 'BMW' at index 1? " +  cars.get(1).equals("BMW"));
        System.out.println("Final ArrayList contains 'Mercedes' at index 1? " + cars.get(1).equals("Mercedes"));
        System.out.println("Final ArrayList contains 'Toyota' at index 2? " +   cars.get(2).equals("Toyota"));
        System.out.println("Final ArrayList contains 'Honda' at index 2? " + cars.get(2).equals("Honda"));
        System.out.println("Final ArrayList contains 'Audi' at index 3? " + cars.get(3).equals("Audi"));
        System.out.println("Final ArrayList contains 'Tesla' at index 3? " + cars.get(3).equals("Tesla"));
        System.out.println("Final ArrayList contains 'BMW' at index 4? " + cars.get(4).equals("BMW"));  
        System.out.println("Final ArrayList contains 'Mercedes' at index 4? " + cars.get(4).equals("Mercedes"));
        // Additional checks for the final state of the ArrayList
        System.out.println("Final ArrayList contains 'Toyota' at index 5? " + cars.get(5).equals("Toyota"));        
        System.out.println("Final ArrayList contains 'Honda' at index 5? " + cars.get(5).equals("Honda"));
        System.out.println("Final ArrayList contains 'Audi' at index 6? " + cars.get(6).equals("Audi"));
        System.out.println("Final ArrayList contains 'Tesla' at index 6? " +    cars.get(6).equals("Tesla"));
        
        // getting the index of a specific element
        int indexOfAudi = cars.indexOf("Audi"); 
        System.out.println("Index of Audi in the ArrayList: " + indexOfAudi);
        int indexOfTesla = cars.indexOf("Tesla");   
        System.out.println("Index of Tesla in the ArrayList: " + indexOfTesla);
        int indexOfBMW = cars.indexOf("BMW");
        System.out.println("Index of BMW in the ArrayList: " + indexOfBMW);
        //setting a new value at a specific index
        cars.set(0, "Nissan");  
        System.out.println("After setting Nissan at index 0: " + cars);
        cars.set(1, "Ford");    
        System.out.println("After setting Ford at index 1: " + cars);
        // checking if the ArrayList contains a specific element
        boolean containsNissan = cars.contains("Nissan");
        System.out.println("Does ArrayList contain Nissan? " + containsNissan);
        boolean containsFord = cars.contains("Ford");
        System.out.println("Does ArrayList contain Ford? " + containsFord);
        // checking if the ArrayList is empty
        boolean isEmpty = cars.isEmpty();
        System.out.println("Is ArrayList empty? " + isEmpty);
        // getting the size of the ArrayList
        int size = cars.size();
        System.out.println("Size of ArrayList: " + size);   
    }
}
