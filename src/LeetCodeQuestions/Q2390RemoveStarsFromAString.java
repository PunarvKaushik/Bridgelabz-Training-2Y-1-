package LeetCodeQuestions;

import java.util.*;

public class Q2390RemoveStarsFromAString {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Q2390RemoveStarsFromAString obj=new Q2390RemoveStarsFromAString();
        String ans=obj.removeStars(s);
        System.out.println(ans);
    }
    public String removeStars(String s) {
        Stack<Character> st = new Stack<>();
        for (char ch : s.toCharArray()) {
            if (ch == '*') {
                st.pop();
            } else {
                st.push(ch);
            }
        }
        StringBuilder str = new StringBuilder();
        for (char ch : st) {
            str.append(ch);
        }
        return str.toString();
    }
    }
