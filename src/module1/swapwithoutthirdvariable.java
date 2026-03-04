package module1;
import java.util.Scanner;
public class swapwithoutthirdvariable {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter fisrt number: ");
        int a=sc.nextInt();
        System.out.print("enter second number:");
        int b=sc.nextInt();
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("after swapping:");
        System.out.println("first number: " + a);
        System.out.println("second number: " + b);
        sc.close();
    }
}
