import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final Scanner SC = new Scanner(System.in);
    public static void main(String[] args) {
        printWelcome();

        while (true) {
            double num1 = readDouble("Enter first number  : ");
            char   op   = readOperator("Enter operator (+ - * /) or 'x' to exit: ");
            if (op == 'x') break;

            double num2 = readDouble("Enter second number : ");

            double result = calculate(num1, op, num2);
            System.out.printf("Result → %.4f%n%n", result);
        }

        System.out.println("Thanks for using the calculator. Goodbye!");
        SC.close();
    }

    private static void printWelcome() {
        System.out.println("=== Java Console Calculator ===");
        System.out.println("Type 'x' as the operator anytime to quit.\n");
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return SC.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("❌  Not a valid number, try again.");
                SC.next();
            }
        }
    }

    private static char readOperator(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = SC.next().trim();
            if (raw.equalsIgnoreCase("x")) return 'x';
            if (raw.length() == 1 && "+-*/".indexOf(raw.charAt(0)) >= 0) {
                return raw.charAt(0);
            }
            System.out.println("❌  Valid operators are +  -  *  /  or x to exit.");
        }
    }

    private static double calculate(double a, char op, double b) {
        switch (op) {
            case '+': return Calculator.add(a, b);
            case '-': return Calculator.subtract(a, b);
            case '*': return Calculator.multiply(a, b);
            case '/': return Calculator.divide(a, b);
            default:  throw new AssertionError("Unexpected op: " + op);
        }
    }
}