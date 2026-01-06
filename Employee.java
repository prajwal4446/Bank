class Employee {
    String name;
    double salary;

    // Constructor
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Method to increase salary by percentage
    void increaseSalary(double percentage) {
        salary = salary + (salary * percentage / 100);
    }

    // Method to display employee details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    // Main method
    public static void main(String[] args) {
        Employee emp = new Employee("Harshith", 50000);

        emp.display();

        emp.increaseSalary(10); // Increase salary by 10%
        System.out.println("\nAfter salary increase:");
        emp.display();
    }
}
