import java.util.Scanner;

public class Car {

    // Instance variables
    String brand;
    String model;
    double price;

    // Constructor
    Car(String brand, String model, double price) {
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

        // Create array to store up to 5 cars
        Car[] cars = new Car[5];

        // Add car objects
        cars[0] = new Car("Honda", "City", 1200000);
        cars[1] = new Car("Toyota", "Camry", 2500000);
        cars[2] = new Car("Hyundai", "Verna", 1100000);
        cars[3] = new Car("Maruti", "Swift", 800000);
        cars[4] = new Car("Tata", "Nexon", 1400000);

        // Scanner for user input
        Scanner sc = new Scanner(System.in);

        // Ask user what car to search
        System.out.print("Enter car brand or model to search: ");
        String search = sc.nextLine();

        // Flag to check if car is found
        boolean found = false;

        // Search logic
        for (int i = 0; i < cars.length; i++) {

            // Compare ignoring case (Honda == honda)
            if (cars[i].brand.equalsIgnoreCase(search) ||
                cars[i].model.equalsIgnoreCase(search)) {

                System.out.println("\nCar Found:");
                cars[i].displayDetails();
                found = true;
                break; // stop searching after found
            }
        }

        // If no car matched
        if (!found) {
            System.out.println("\nCar not found.");
        }

        sc.close();
    }
}
