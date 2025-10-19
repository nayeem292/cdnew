package cdexp1;
import java.util.*;
public class exp5 {
    static String[][] g;
    static String[] first, follow;
    static List<String> nt = new ArrayList<>();
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of productions: ");
        int n = sc.nextInt(); sc.nextLine();
        g = new String[n][2];
        for (int i = 0; i < n; i++) {
            System.out.print("P" + (i + 1) + ": ");
            String[] p = sc.nextLine().replaceAll("\\s+", "").split("->");
            nt.add(p[0]); g[i][0] = p[0]; g[i][1] = p[1];
        }
        first = new String[n]; follow = new String[n];
        for (int i = 0; i < n; i++) first[i] = findFirst(i);
        for (int i = 0; i < n; i++) follow[i] = findFollow(i);

        System.out.println("\nFIRST sets:");
        for (int i = 0; i < n; i++) System.out.println(nt.get(i) + " : " + set(first[i]));
        System.out.println("\nFOLLOW sets:");
        for (int i = 0; i < n; i++) System.out.println(nt.get(i) + " : " + set(follow[i]));
        sc.close();
    }
    static String set(String s) {
        StringBuilder r = new StringBuilder("{");
        for (char c : s.toCharArray()) if (r.indexOf(c + "") == -1) r.append(c).append(",");
        if (r.charAt(r.length() - 1) == ',') r.deleteCharAt(r.length() - 1);
        return r.append("}").toString();
    }
    static String findFirst(int i) {
        String res = "";
        for (String p : g[i][1].split("\\|")) {
            char c = p.charAt(0);
            res += nt.contains(c + "") ? findFirst(nt.indexOf(c + "")) : c;
        }
        return res;
    }
    static String findFollow(int i) {
        Set<Character> r = new HashSet<>();
        if (i == 0) r.add('$');
        for (int x = 0; x < g.length; x++)
            for (String p : g[x][1].split("\\|")) {
                int pos = p.indexOf(nt.get(i).charAt(0));
                if (pos == -1) continue;
                if (pos < p.length() - 1) {
                    char nxt = p.charAt(pos + 1);
                    if (!nt.contains(nxt + "")) r.add(nxt);
                    else for (char c : first[nt.indexOf(nxt + "")].toCharArray())
                        if (c != 'e') r.add(c);
                } else if (follow[nt.indexOf(g[x][0])] != null)
                    for (char c : follow[nt.indexOf(g[x][0])].toCharArray()) r.add(c);
            }
        StringBuilder s = new StringBuilder();
        for (char c : r) s.append(c);
        return s.toString();
    }
}
