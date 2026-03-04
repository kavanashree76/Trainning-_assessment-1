package module2;
import java.util.Scanner;
import java.util. Scanner;
public class primenum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a number:");
        int num = sc.nextInt();
        boolean isprime = true;
        if (num <=1) {
            isprime = false;
        }
        else {
            for (int i=2; i <= num/2; i++) {
                if (num % i == 0) {
                    isprime = false;
                    break;
                }
            }
        }
        if (isprime) {
            System.out.println("number is prime");
        }
        else {
            System.out.println("number is not prime ");
        }
    }
}
