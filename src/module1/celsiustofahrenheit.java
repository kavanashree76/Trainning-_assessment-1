package module1;
import java.util.Scanner;
public class celsiustofahrenheit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter temprature in celsius:");
        double celsius=sc.nextDouble();
        double fahrenheit=(celsius*9/5) + 32;
        System.out.println("temprature in fahrenheit:" + fahrenheit);
        sc.close();
    }
}
