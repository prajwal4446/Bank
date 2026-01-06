import java.util.Scanner;

class Product {
    String name;
    double price;

    // Constructor
    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Method to apply discount (discountPercentage in %)
    void applyDiscount(double discountPercentage) {
        double discountAmount = (price * discountPercentage) / 100;
        price = price - discountAmount;
    }

    // Method to display product details
    void display() {
        System.out.println("Product Name: " + name);
        System.out.println("Price after discount: $" + price);
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter product name: ");
        String name = sc.nextLine();

        System.out.print("Enter product price: ");
        double price = sc.nextDouble();

        System.out.print("Enter discount percentage: ");
        double discount = sc.nextDouble();

        // Create Product object
        Product prod = new Product(name, price);

        // Apply discount
        prod.applyDiscount(discount);

        // Display final product details
        prod.display();

        sc.close();
    }
}
