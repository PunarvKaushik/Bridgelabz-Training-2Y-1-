package LeetCodeQuestions;
import java.util.*;
public class Q844BackspaceStringCompare {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String t = sc.next();
        Q844BackspaceStringCompare obj = new Q844BackspaceStringCompare();
        boolean ans=obj.backspaceCompare(s,t);
        System.out.println(ans);
    }
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> st1=new Stack<>();
        Stack<Character> st2=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='#'){
                if(st1.isEmpty()){
                    continue;
                }
                st1.pop();
            }
            else{
                st1.push(s.charAt(i));
            }
        }
        for(int i=0;i<t.length();i++){
            if(t.charAt(i)=='#'){
                if(st2.isEmpty()){
                    continue;
                }
                st2.pop();
            }
            else{
                st2.push(t.charAt(i));
            }
        }
        if(st1.equals(st2)){
            return true;
        }
        return false;
    }
}
