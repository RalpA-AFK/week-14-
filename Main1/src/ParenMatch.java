import java.util.*;
public class ParenMatch {
    private static void match(String x) {
        Deque<Character> st = new ArrayDeque<>();
        for (int k = 0; k < x.length(); k++) {
            char c = x.charAt(k);
            if (c == '(') st.push(c);
            else if (c == ')') {
                if (st.isEmpty()) {
                    System.out.println("Too many right parentheses: " + x.substring(0, k+1));
                    return;
                }
                st.pop();
            }
        }
        if (!st.isEmpty()) {
            System.out.println("Excess left parentheses: " + x);
            return;
        }
        System.out.println("Parentheses match");
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a expression gated with parentheses: ");
        match(in.nextLine());
    }
}