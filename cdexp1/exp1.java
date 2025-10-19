package cdexp1;
import java.util.*;

public class exp1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        while (true) {
            System.out.println("1. Enter the string");
            System.out.println("2. Exit");
            System.out.print("Enter a choice: ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number (1 or 2).");
                sc.next(); // clear invalid input
                continue;
            }
            n = sc.nextInt();
            if (n == 2) {
                System.out.println("Exiting program...");
                break;
            } else if (n == 1) {
                System.out.print("Enter the string: ");
                String s = sc.next();
                if (s.endsWith("abc")) {
                    System.out.println(s + " is Accepted");
                } else {
                    System.out.println(s + " is Not Accepted");
                }
            } else {
                System.out.println("Invalid choice! Please enter 1 or 2.");
            }
        }
        sc.close();
    }
}
