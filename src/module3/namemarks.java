package module3;
import java.util.Scanner;
public class namemarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your name:");
        String name = sc.nextLine();
        System.out.print("enter your marks:");
        int marks = sc.nextInt();
        System.out.println("\n---Student Details----");
        System.out.println("name :"+name);
        System.out.println("marks :"+marks);
        sc.close();
    }


}
