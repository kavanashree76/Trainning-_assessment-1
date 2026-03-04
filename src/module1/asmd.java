package module1;
import java.util.Scanner;
public class asmd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number:");
        double num1=sc.nextDouble();
        System.out.println("enter second number:");
        double num2=sc.nextDouble();
        System.out.println("addition:" +(num1 + num2));
        System.out.println("subtraction:" +(num1 - num2));
        System.out.println("multiplication:" +(num1 * num2));
        if (num2 != 0) {
            System.out.println("division: "+(num1/num2));
        }
        else {
            System.out.println("division not possible(cannot divide by zeo)");
        }
        sc.close();
    }
}
