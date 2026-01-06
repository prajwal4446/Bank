import java.util.Scanner;

class Rectangle {
    double length;
    double width;

    // Constructor
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Method to calculate area
    double getArea() {
        return length * width;
    }

    // Method to calculate perimeter
    double getPerimeter() {
        return 2 * (length + width);
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = sc.nextDouble();

        System.out.print("Enter width: ");
        double width = sc.nextDouble();

        Rectangle rect = new Rectangle(length, width);

        System.out.println("Area of Rectangle: " + rect.getArea());
        System.out.println("Perimeter of Rectangle: " + rect.getPerimeter());

        sc.close();
    }
}
