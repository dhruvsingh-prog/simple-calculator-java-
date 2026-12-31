import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your number:");
        double num = sc.nextDouble();

        System.out.println("Enter second number:");
        double num2 = sc.nextDouble();

        System.out.println("Enter operator (+, -, *, /):");
        char operator = sc.next().charAt(0);

        double Result;

        switch (operator) {
            case '+':
                Result = num + num2;
                System.out.println("Result: " + Result);
                break;
            case '-':
                Result = num - num2;
                System.out.println("Result: " + Result);
                break;
            case '*':
                Result = num * num2;
                System.out.println("Result: " + Result);
                break;
            case '/':
                if (num2 != 0) {
                    Result = num / num2;
                    System.out.println("Result: " + Result);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;
            default:
                System.out.println("Error: invalid operator.");
        }
    }
}
