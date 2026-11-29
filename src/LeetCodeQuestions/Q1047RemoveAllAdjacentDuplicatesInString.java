package LeetCodeQuestions;

import java.util.*;

public class Q1047RemoveAllAdjacentDuplicatesInString {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        Q1047RemoveAllAdjacentDuplicatesInString obj=new Q1047RemoveAllAdjacentDuplicatesInString();
        String ans=obj.removeDuplicates(s);
        System.out.println(ans);
    }
    public String removeDuplicates(String s) {
        Stack<Character> st=new Stack<>();
        for(char ch : s.toCharArray()){
            if(st.isEmpty()){
                st.push(ch);
            }
            else if(st.peek()==ch){
                st.pop();
            }
            else{
                st.push(ch);
            }
        }
        StringBuilder ans=new StringBuilder();
        for(char ch : st){
            ans.append(ch);
        }
        return ans.toString();
    }
}
