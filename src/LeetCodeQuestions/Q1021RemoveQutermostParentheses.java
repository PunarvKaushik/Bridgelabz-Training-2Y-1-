package LeetCodeQuestions;

import java.util.*;

public class Q1021RemoveQutermostParentheses {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        Q1021RemoveQutermostParentheses obj=new Q1021RemoveQutermostParentheses();
        String ans=obj.removeOuterParentheses(s);
        System.out.println(ans);
    }
    public String removeOuterParentheses(String s) {
        Stack<Character> st=new Stack<>();
        String result="";
        for(char ch : s.toCharArray()){
            if(ch=='('){
                if(!st.isEmpty()){
                    result+=ch;
                }
                st.push(ch);
            }
            else{
                st.pop();
                if(!st.isEmpty()){
                    result+=ch;
                }
            }
        }
        return result;
    }
}
