package module3;
import java.util.Scanner;
public class posnegzero {
    public static void checkNumber(int num) {
        if (num > 0) {
            System.out.println("positive number");
        }
        else if (num < 0) {
            System.out.println("negative number");
        } else {
            System.out.println("zero");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number:");
        int number = sc.nextInt();
        checkNumber(number);
    }
}
