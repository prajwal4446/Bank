import java.util.Scanner;

class ATM {
    private int pin = 7019;
    private double balance = 5000;

    // Validate PIN
    public boolean validatePin(int enteredPin) {
        return enteredPin == pin;
    }

    // Change PIN (setter)
    public boolean changePin(int oldPin, int newPin) {
        if (oldPin == pin && newPin >= 1000 && newPin <= 9999) {
            pin = newPin;
            return true;
        }
        return false;
    }

    // Get balance
    public double getBalance() {
        return balance;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: ₹" + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }
}

public class ATMTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATM atm = new ATM();

        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        if (!atm.validatePin(enteredPin)) {
            System.out.println("Invalid PIN. Access denied!");
            return;
        }

        System.out.println("PIN verified successfully!");

        while (true) {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Change PIN");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Balance: ₹" + atm.getBalance());
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    atm.deposit(sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter withdraw amount: ");
                    atm.withdraw(sc.nextDouble());
                    break;

                case 4:
                    System.out.print("Enter old PIN: ");
                    int oldPin = sc.nextInt();

                    System.out.print("Enter new PIN: ");
                    int newPin = sc.nextInt();

                    if (atm.changePin(oldPin, newPin)) {
                        System.out.println("PIN changed successfully!");
                    } else {
                        System.out.println("PIN change failed! Check old PIN or new PIN format.");
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using ATM!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
