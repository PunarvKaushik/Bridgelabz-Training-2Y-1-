package LeetCodeQuestions;
import java.util.*;
public class Q20ValidParentheses {
    public static void main(){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        Q20ValidParentheses obj=new Q20ValidParentheses();
        boolean ans=obj.isValid(s);
        System.out.println(ans);
    }
    public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        for(char ch : s.toCharArray()){
            if(st.isEmpty()){
                if(ch=='('||ch=='{'||ch=='['){
                    st.push(ch);
                }
                else{
                    return false;
                }
            }
            else if(ch==')'  && !st.isEmpty()){
                if(st.peek()=='('){
                    st.pop();
                }
                else{
                    st.push(ch);
                }
            }
            else if(ch=='}' && !st.isEmpty()){
                if(st.peek()=='{'){
                    st.pop();
                }
                else{
                    st.push(ch);
                }
            }
            else if(ch==']'  && !st.isEmpty()){
                if(st.peek()=='['){
                    st.pop();
                }
                else{
                    st.push(ch);
                }
            }
            else{
                st.push(ch);
            }
        }
        if(st.isEmpty()){
            return true;
        }
        return false;
    }
}
