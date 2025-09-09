// GUI Mini-Project: Car Inventory System with JOptionPane
 //Features
//Add, remove, update, search, and display cars

//Use ArrayList<Car> for dynamic storage

//Input/output via JOptionPane dialogs

//Encapsulation with validation
import javax.swing.*;
import java.io.*;
import java.util.ArrayList;

class Car {
    private String model;
    private String color;

    public Car(String model, String color) {
        this.model = model;
        this.color = color;
    }

    public String getModel() { return model; }
    public String getColor() { return color; }

    public String getDetails() {
        return model + "," + color;
    }

    @Override
    public String toString() {
        return "🚗 Model: " + model + ", Color: " + color;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Car) {
            Car other = (Car) obj;
            return model.equalsIgnoreCase(other.model) && color.equalsIgnoreCase(other.color);
        }
        return false;
    }
}

public class CarInventoryWithFile {
    private static final String FILE_NAME = "cars.txt";
    private static ArrayList<Car> inventory = new ArrayList<>();

    public static void main(String[] args) {
        loadFromFile();

        boolean running = true;
        while (running) {
            String[] options = {"Add Car", "Remove Car", "Display All", "Save & Exit"};
            int choice = JOptionPane.showOptionDialog(null, "📋 Choose an action:", "Car Inventory System",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

            switch (choice) {
                case 0:
                    String model = JOptionPane.showInputDialog("Enter car model:");
                    String color = JOptionPane.showInputDialog("Enter car color:");
                    inventory.add(new Car(model, color));
                    JOptionPane.showMessageDialog(null, "✅ Car added.");
                    break;

                case 1:
                    String remModel = JOptionPane.showInputDialog("Enter model to remove:");
                    String remColor = JOptionPane.showInputDialog("Enter color to remove:");
                    Car toRemove = new Car(remModel, remColor);
                    if (inventory.remove(toRemove)) {
                        JOptionPane.showMessageDialog(null, "✅ Car removed.");
                    } else {
                        JOptionPane.showMessageDialog(null, "❌ Car not found.");
                    }
                    break;

                case 2:
                    StringBuilder allCars = new StringBuilder();
                    for (Car c : inventory) {
                        allCars.append(c.toString()).append("\n");
                    }
                    JOptionPane.showMessageDialog(null, allCars.length() > 0 ? allCars.toString() : "🚫 No cars in inventory.");
                    break;

                case 3:
                    saveToFile();
                    running = false;
                    break;

                default:
                    running = false;
            }
        }
    }

    private static void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    inventory.add(new Car(parts[0], parts[1]));
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "⚠️ No previous data found.");
        }
    }

    private static void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Car c : inventory) {
                writer.write(c.getDetails());
                writer.newLine();
            }
            JOptionPane.showMessageDialog(null, "💾 Inventory saved to file.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "❌ Error saving file.");
        }
    }
}
