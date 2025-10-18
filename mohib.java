
import java.util.Scanner;

class Calculator {

    // Method for Addition
    public double add(double a, double b) {
        return a + b;
    }

    // Method for Subtraction
    public double subtract(double a, double b) {
        return a - b;
    }

    // Method for Multiplication
    public double multiply(double a, double b) {
        return a * b;
    }

    // Method for Division
    public double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Division by zero is not allowed!");
            return 0;
        }
        return a / b;
    }
}

public class SimpleCalculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Calculator calc = new Calculator(); // Create object of Calculator class

        System.out.println("=== Simple Calculator ===");
        System.out.print("Enter first number: ");
        double num1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

        System.out.println("\nChoose an operation:");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.print("Enter your choice: ");
        int choice = input.nextInt();

        double result = 0;

        switch (choice) {
            case 1:
                result = calc.add(num1, num2);
                System.out.println("Result: " + result);
                break;
            case 2:
                result = calc.subtract(num1, num2);
                System.out.println("Result: " + result);
                break;
            case 3:
                result = calc.multiply(num1, num2);
                System.out.println("Result: " + result);
                break;
            case 4:
                result = calc.divide(num1, num2);
                System.out.println("Result: " + result);
                break;
            default:
                System.out.println("Invalid choice! Please select 1-4.");
        }

        input.close();
    }
}

