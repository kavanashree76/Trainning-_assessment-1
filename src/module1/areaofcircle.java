package module1;
import java.util.Scanner;
public class areaofcircle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter radius:");
        double radius=sc.nextDouble();
        double area = Math.PI*radius*radius;
        System.out.println("area of circle: "+area);
        sc.close();
    }
}
