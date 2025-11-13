import java.util.Scanner;

public class Calculator{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Simple Calculator =====");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.print("Enter your choice (1-4): ");

        int choice = sc.nextInt();

        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        double result = 0;

        switch (choice) {
            case 1:
                result = num1 + num2;
                System.out.println("Result (Addition): " + result);
                break;
            case 2:
                result = num1 - num2;
                System.out.println("Result (Subtraction): " + result);
                break;
            case 3:
                result = num1 * num2;
                System.out.println("Result (Multiplication): " + result);
                break;
            case 4:
                if (num2 != 0)
                    result = num1 / num2;
                else {
                    System.out.println("Error! Division by zero not allowed.");
                    sc.close();
                    return;
                }
                System.out.println("Result (Division): " + result);
                break;
            default:
                System.out.println("Invalid choice! Please choose between 1 and 4.");
        }

        sc.close();
    }
}
