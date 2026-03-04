package module3;
import java.util.Scanner;

public class AddSubtract {

    // Method for addition
    public static int add(int a, int b) {
        return a + b;
    }

    // Method for subtraction
    public static int subtract(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        int sum = add(num1, num2);
        int difference = subtract(num1, num2);

        System.out.println("Addition: " + sum);
        System.out.println("Subtraction: " + difference);

        sc.close();
    }
}
