package cdexp1;
import java.util.*;

public class exp4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of productions:");
        int n = sc.nextInt();
        sc.nextLine();

        String[] productions = new String[n];
        System.out.println("Enter the productions:");
        for (int i = 0; i < n; i++) {
            productions[i] = sc.nextLine();
        }
        eliminateLeftFactoring(productions);
        sc.close();
    }
    private static void eliminateLeftFactoring(String[] productions) {
        boolean leftFactored = false;
        for (String production : productions) {
            String[] parts = production.split("->");
            if (parts.length < 2) continue;
            String lhs = parts[0].trim();
            String[] rhs = parts[1].split("[/|]");
            String prefix = findCommonPrefix(rhs);
            if (!prefix.isEmpty()) {
                leftFactored = true;
                System.out.println(lhs + " -> " + prefix + lhs + "'");
                List<String> newRhs = new ArrayList<>();
                for (String r : rhs) {
                    if (r.startsWith(prefix)) {
                        String suffix = r.substring(prefix.length());
                        if (suffix.isEmpty()) suffix = "ε"; 
                        newRhs.add(suffix);
                    } else {
                        System.out.println(lhs + " -> " + r); 
                    }
                }
                System.out.println(lhs + "' -> " + String.join(" | ", newRhs));
            }
        }
        if (!leftFactored) {
            System.out.println("Given productions do not have left factoring");
        }
    }
    private static String findCommonPrefix(String[] rhs) {
        String prefix = rhs[0];
        for (int i = 1; i < rhs.length; i++) {
            while (!rhs[i].startsWith(prefix)) {
                if (prefix.length() == 0) return "";
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }
        return prefix;
    }
}
