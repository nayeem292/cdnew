package cdexp1;
import java.util.*;

public class exp8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input terminals
        System.out.print("Enter terminals (operands + operators, e.g., a+b*): ");
        String terminals = sc.nextLine().trim();
        char[] ter = (terminals + "$").toCharArray(); // include $ as end-marker
        int n = ter.length;

        // Input precedence table
        char[][] prec = new char[n][n];
        System.out.println("Enter operator precedence table:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++) {
                System.out.printf("prec[%c][%c]: ", ter[i], ter[j]);
                prec[i][j] = sc.next().charAt(0);
            }

        // Input string
        System.out.print("Enter input string: ");
        String input = sc.nextLine().trim() + "$";

        // Parsing stack
        Stack<Character> stack = new Stack<>();
        stack.push('$');
        int i = 0;

        System.out.println("\nSTACK\tINPUT\tACTION");
        while (true) {
            char top = stack.peek();
            char a = input.charAt(i);

            // Find indices in terminals
            int row = 0, col = 0;
            for (int k = 0; k < n; k++) {
                if (ter[k] == top) col = k;
                if (ter[k] == a) row = k;
            }

            System.out.print(stack + "\t" + input.substring(i) + "\t");

            if (top == '$' && a == '$') {
                System.out.println("Accepted");
                break;
            }

            if (prec[col][row] == '<' || prec[col][row] == '=') {
                stack.push(a);
                System.out.println("Shift " + a);
                i++;
            } else if (prec[col][row] == '>') {
                // Reduce until we see '<'
                while (stack.peek() != ter[col]) stack.pop();
                stack.pop(); // remove '<'
                System.out.println("Reduce");
            } else {
                System.out.println("Rejected");
                break;
            }
        }

        sc.close();
    }
}
