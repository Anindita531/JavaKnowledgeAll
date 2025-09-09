import java.util.ArrayList;
import java.util.Collections;

class Car {
    private String model;
    private String color;

    public Car(String model, String color) {
        this.model = model;
        this.color = color;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if (color != null && !color.trim().isEmpty()) {
            this.color = color;
        } else {
            System.out.println("❌ Invalid color.");
        }
    }

    public void display() {
        System.out.println("🚗 Model: " + model + ", Color: " + color);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Car) {
            Car other = (Car) obj;
            return this.model.equals(other.model) && this.color.equals(other.color);
        }
        return false;
    }
}

public class ObjectListArrayList{
    public static void main(String[] args) {
        ArrayList<Car> cars = new ArrayList<>();

        // Add 3 cars
        cars.add(new Car("Toyota", "Red"));
        cars.add(new Car("Honda", "Blue"));
        cars.add(new Car("Ford", "Black"));

        // Display all
        System.out.println("📋 Car List:");
        for (Car c : cars) {
            c.display();
        }

        // Update color of second car
        cars.get(1).setColor("Green");

        // Remove a car by object
        Car toRemove = new Car("Ford", "Black");
        cars.remove(toRemove);

        // Display updated list
        System.out.println("\n Updated Car List:");
        for (Car c : cars) {
            c.display();
        }

        // Sort ArrayList of integers
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(42);
        nums.add(15);
        nums.add(88);
        nums.add(3);

        Collections.sort(nums);
        System.out.println("\n Sorted Numbers: " + nums);
    }
}
