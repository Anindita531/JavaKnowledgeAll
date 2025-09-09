// File: CarDemo.java
class Car {
    // Attributes (variables)
    String color;
    String model;

    // Method (behavior)
    void display() {
        System.out.println("Car model: " + model);
        System.out.println("Car color: " + color);
    }
}

public class CarDemo {
    public static void main(String[] args) {
        // Creating object of Car
        Car myCar = new Car();
        
        // Setting values
        myCar.color = "Red";
        myCar.model = "Toyota";

        // Calling method
        myCar.display();
    }
}
