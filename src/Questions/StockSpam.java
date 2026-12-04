package Questions;
import java.util.*;
public class StockSpam {

        public static int[] calculateSpan(int[] prices) {
            if (prices == null || prices.length == 0) {
                return new int[0];
            }

            int n = prices.length;
            int[] span = new int[n];
            Deque<Integer> stack = new ArrayDeque<>();

            for (int i = 0; i < n; i++) {
                while (!stack.isEmpty() && prices[stack.peek()] <= prices[i]) {
                    stack.pop();
                }
                span[i] = stack.isEmpty() ? (i + 1) : (i - stack.peek());
                stack.push(i);
            }

            return span;
        }

        public static void main(String[] args) {
            int[] prices = {100, 80, 60, 70, 60, 75, 85};
            int[] spans = calculateSpan(prices);
            System.out.println(Arrays.toString(spans));
        }
    }
