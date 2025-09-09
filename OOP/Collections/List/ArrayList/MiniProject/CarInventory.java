import java.util.ArrayList;
import java.util.Scanner;

class Car {
    private String model;
    private String color;

    public Car(String model, String color) {
        setModel(model);
        setColor(color);
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) {
            System.out.println("❌ Invalid model!");
        } else {
            this.model = model;
        }
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        if (color == null || color.trim().isEmpty()) {
            System.out.println("❌ Invalid color!");
        } else {
            this.color = color;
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

public class CarInventory {
    public static void main(String[] args) {
        ArrayList<Car> inventory = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n  Car Inventory Menu:");
            System.out.println("1. Add Car");
            System.out.println("2. Remove Car");
            System.out.println("3. Update Car");
            System.out.println("4. Search Car");
            System.out.println("5. Display All Cars");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter model: ");
                    String model = sc.nextLine();
                    System.out.print("Enter color: ");
                    String color = sc.nextLine();
                    inventory.add(new Car(model, color));
                    System.out.println("Car added.");
                    break;

                case 2:
                    System.out.print("Enter model to remove: ");
                    String remModel = sc.nextLine();
                    System.out.print("Enter color to remove: ");
                    String remColor = sc.nextLine();
                    Car toRemove = new Car(remModel, remColor);
                    if (inventory.remove(toRemove)) {
                        System.out.println(" Car removed.");
                    } else {
                        System.out.println(" Car not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter index to update: ");
                    int idx = sc.nextInt();
                    sc.nextLine();
                    if (idx >= 0 && idx < inventory.size()) {
                        System.out.print("New model: ");
                        String newModel = sc.nextLine();
                        System.out.print("New color: ");
                        String newColor = sc.nextLine();
                        inventory.get(idx).setModel(newModel);
                        inventory.get(idx).setColor(newColor);
                        System.out.println("Car updated.");
                    } else {
                        System.out.println(" Invalid index.");
                    }
                    break;

                case 4:
                    System.out.print("Enter model to search: ");
                    String searchModel = sc.nextLine();
                    boolean found = false;
                    for (Car c : inventory) {
                        if (c.getModel().equalsIgnoreCase(searchModel)) {
                            c.display();
                            found = true;
                        }
                    }
                    if (!found) System.out.println("❌ No car found with that model.");
                    break;

                case 5:
                    System.out.println("All Cars:");
                    for (Car c : inventory) {
                        c.display();
                    }
                    break;

                case 6:
                    running = false;
                    System.out.println(" Exiting...");
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
            }
        }

        sc.close();
    }
}
























