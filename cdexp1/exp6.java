package cdexp1;
import java.util.*;

public class exp6 {
    static List<String> NT = new ArrayList<>();
    static Set<Character> T = new HashSet<>();
    static String[][] G;
    static Map<String, Map<Character, String>> table = new HashMap<>();
    static Map<String, Set<Character>> first = new HashMap<>(), follow = new HashMap<>();
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); sc.nextLine();
        G = new String[n][2];
        for (int i = 0; i < n; i++) {
            String[] p = sc.nextLine().split("->");
            G[i][0] = p[0]; G[i][1] = p[1];
            if (!NT.contains(p[0])) NT.add(p[0]);
        }
        for (String[] prod : G) for (char c : prod[1].toCharArray())
            if (!NT.contains(c+"") && c!='|' && c!='@') T.add(c);

        for (String nt : NT) { first.put(nt, new HashSet<>()); follow.put(nt, new HashSet<>()); }
        follow.get(NT.get(0)).add('$');
        computeFirst(); computeFollow(); buildTable();

        String in = sc.nextLine() + "$";
        System.out.println(parse(in) ? "✅ Accepted" : "❌ Rejected");
    }
    static void computeFirst() {
        boolean ch; do {
            ch = false;
            for (String[] p : G) for (String alt : p[1].split("\\|")) {
                Set<Character> f = firstOfString(alt);
                if (first.get(p[0]).addAll(f)) ch = true;
            }
        } while(ch);
    }
    static Set<Character> firstOfString(String s) {
        Set<Character> res = new HashSet<>();
        if (s.equals("@")) { res.add('@'); return res; }
        for (int i=0;i<s.length();i++) {
            char c = s.charAt(i);
            if (!NT.contains(c+"")) { res.add(c); break; }
            Set<Character> f = new HashSet<>(first.get(c+""));
            if (f.contains('@')) { f.remove('@'); res.addAll(f); if(i==s.length()-1) res.add('@'); }
            else { res.addAll(f); break; }
        }
        return res;
    }
    static void computeFollow() {
        boolean ch; do {
            ch = false;
            for (String[] p : G) for (String alt : p[1].split("\\|")) {
                for (int i=0;i<alt.length();i++) {
                    char B = alt.charAt(i); if(!NT.contains(B+"")) continue;
                    Set<Character> trail = new HashSet<>();
                    boolean addFollow = false;
                    if (i+1<alt.length()) { trail = firstOfString(alt.substring(i+1)); if(trail.contains('@')) { trail.remove('@'); addFollow=true; } }
                    else addFollow = true;
                    if(follow.get(B+"").addAll(trail)) ch=true;
                    if(addFollow && follow.get(B+"").addAll(follow.get(p[0]))) ch=true;
                }
            }
        } while(ch);
    }
    static void buildTable() {
        for (String nt : NT) table.put(nt, new HashMap<>());
        for (String[] p : G) for (String alt : p[1].split("\\|")) {
            Set<Character> f = firstOfString(alt);
            for (char c : f) if (c!='@') table.get(p[0]).put(c, alt);
            if (f.contains('@')) for (char c : follow.get(p[0])) table.get(p[0]).put(c, "@");
        }
    }
    static boolean parse(String s) {
        Stack<Character> st = new Stack<>(); st.push('$'); st.push(NT.get(0).charAt(0));
        int i=0; while(!st.isEmpty()) {
            char top = st.pop(), a = s.charAt(i);
            if(top==a){i++;continue;}
            if(!NT.contains(top+"")) return false;
            String prod = table.get(top+"").get(a);
            if(prod==null) return false;
            if(!prod.equals("@")) for(int j=prod.length()-1;j>=0;j--) st.push(prod.charAt(j));
        }
        return i==s.length();
    }
}
