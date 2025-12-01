import java.util.*;
public class Evaluate {
    public static void main(String[] args) {
        Scanner src = new Scanner(System.in);
        Deque<String> op = new ArrayDeque<>();
        Deque<Double> val = new ArrayDeque<>();
        while (src.hasNext()) {
            String t = src.next();
            if (t.equals("(")) continue;
            if (t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/") || t.equals("sqrt")) {
                op.push(t);
                continue;
            }
            if (t.equals(")")) {
                String o = op.pop();
                double v = val.pop();
                if (o.equals("+")) v = val.pop() + v;
                else if (o.equals("-")) v = val.pop() - v;
                else if (o.equals("*")) v = val.pop() * v;
                else if (o.equals("/")) v = val.pop() / v;
                else v = Math.sqrt(v);
                val.push(v);
                continue;
            }
            val.push(Double.valueOf(t));
        }
        System.out.println(val.pop());
    }
}