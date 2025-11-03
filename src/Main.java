import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter the first number: ");
        double number1 = scan.nextDouble();

        System.out.println("Enter the operation type (+, -, *, /): ");
        char operation = scan.next().charAt(0); // used to get the operation type

        System.out.println("Enter the second number: ");
        double number2 = scan.nextDouble();

        switch (operation) {
            case '+':
                System.out.println("Result: " + (number1 + number2));
                break;
            case '-':
                System.out.println("Result: " + (number1 - number2));
                break;
            case '*':
                System.out.println("Result: " + (number1 * number2));
                break;
            case '/':
                if (number2 != 0) {
                    System.out.println("Result: " + (number1 / number2));
                } else {
                    System.out.println("You can't divide a number by zero!");
                }
                break;
            default:
                System.out.println("Invalid operation entered!");
        }

        scan.close();
    }
}
