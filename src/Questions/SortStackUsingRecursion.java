package Questions;

import java.util.*;

public class SortStackUsingRecursion {
        public static void sortStack(Deque<Integer> stack) {
            if (stack.isEmpty()) {
                return;
            }
            int top = stack.pop();
            sortStack(stack);
            insertSorted(stack, top);
        }

        private static void insertSorted(Deque<Integer> stack, int element) {
            if (stack.isEmpty() || stack.peek() <= element) {
                stack.push(element);
                return;
            }
            int temp = stack.pop();
            insertSorted(stack, element);
            stack.push(temp);
        }

        public static void main(String[] args) {
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(34);
            stack.push(3);
            stack.push(31);
            stack.push(98);
            stack.push(92);
            stack.push(23);
            sortStack(stack);
            while (!stack.isEmpty()) {
                System.out.print(stack.pop() + " ");
            }
        }
    }
