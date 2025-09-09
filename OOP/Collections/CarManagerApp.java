import java.util.ArrayList;
import java.util.Scanner;

class Car {
    private String color;
    private String model;

    public Car() {
        this.color = "Unknown Color";
        this.model = "Unknown Model";
    }

    public Car(String model, String color) {
        setModel(model);
        setColor(color);
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if (color == null || color.trim().isEmpty()) {
            System.out.println(" Invalid color! Keeping previous value: " + this.color);
        } else {
            this.color = color;
        }
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) {
            System.out.println("❌ Invalid model! Keeping previous value: " + this.model);
        } else {
            this.model = model;
        }
    }

    public void display() {
        System.out.println("🚗 Model: " + model + ", Color: " + color);
    }
}

public class CarManagerApp {
    public static void main(String[] args) {
        ArrayList<Car> carList = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n📋 Menu:");
            System.out.println("1. Add Car");
            System.out.println("2. View Cars");
            System.out.println("3. Update Car");
            System.out.println("4. Remove Car");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter model: ");
                    String model = sc.nextLine();
                    System.out.print("Enter color: ");
                    String color = sc.nextLine();
                    Car newCar = new Car(model, color);
                    carList.add(newCar);
                    System.out.println(" Car added.");
                    break;

                case 2:
                    System.out.println(" Car List:");
                    for (int i = 0; i < carList.size(); i++) {
                        System.out.print("[" + i + "] ");
                        carList.get(i).display();
                    }
                    break;

                case 3:
                    System.out.print("Enter index to update: ");
                    int idx = sc.nextInt();
                    sc.nextLine();
                    if (idx >= 0 && idx < carList.size()) {
                        System.out.print("New model: ");
                        String newModel = sc.nextLine();
                        System.out.print("New color: ");
                        String newColor = sc.nextLine();
                        carList.get(idx).setModel(newModel);
                        carList.get(idx).setColor(newColor);
                        System.out.println(" Car updated.");
                    } else {
                        System.out.println(" Invalid index.");
                    }
                    break;

                case 4:
                    System.out.print("Enter index to remove: ");
                    int removeIdx = sc.nextInt();
                    if (removeIdx >= 0 && removeIdx < carList.size()) {
                        carList.remove(removeIdx);
                        System.out.println("🗑️ Car removed.");
                    } else {
                        System.out.println("❌ Invalid index.");
                    }
                    break;

                case 5:
                    System.out.println("👋 Exiting...");
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
            }
        } while (choice != 5);

        sc.close();
    }
}
