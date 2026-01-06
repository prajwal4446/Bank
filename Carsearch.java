import java.util.ArrayList;
import java.util.Scanner;

public class Carsearch {

    // Instance variables
    String brand;
    String model;
    double price;

    // Constructor
    Carsearch(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    // Method to display car details
    void displayDetails() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Car Model: " + model);
        System.out.println("Car Price: " + price);
        System.out.println("-----------------------");
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Car> cars = new ArrayList<>();
        int choice;

        // Menu loop
        do {
            System.out.println("\n===== Car Management Menu =====");
            System.out.println("1. Add a Car");
            System.out.println("2. Display All Cars");
            System.out.println("3. Search a Car");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    // Add a new car
                    System.out.print("Enter Car Brand: ");
                    String brand = sc.nextLine();

                    System.out.print("Enter Car Model: ");
                    String model = sc.nextLine();

                    System.out.print("Enter Car Price: ");
                    double price = sc.nextDouble();
                    sc.nextLine(); // consume newline

                    cars.add(new Car(brand, model, price));
                    System.out.println("Car added successfully!");
                    break;

                case 2:
                    // Display all cars
                    if (cars.isEmpty()) {
                        System.out.println("No cars to display.");
                    } else {
                        System.out.println("\nAll Cars:");
                        for (Car car : cars) {
                            car.displayDetails();
                        }
                    }
                    break;

                case 3:
                    // Search for a car
                    if (cars.isEmpty()) {
                        System.out.println("No cars to search.");
                        break;
                    }

                    System.out.print("Enter Car Brand or Model to search: ");
                    String search = sc.nextLine();
                    boolean found = false;

                    for (Car car : cars) {
                        if (car.brand.equalsIgnoreCase(search) || car.model.equalsIgnoreCase(search)) {
                            System.out.println("\nCar Found:");
                            car.displayDetails();
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Car not found.");
                    }
                    break;

                case 4:
                    // Exit
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
