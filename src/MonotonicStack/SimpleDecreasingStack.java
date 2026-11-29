package MonotonicStack;
import java.util.*;
public class SimpleDecreasingStack {
    public static void main(String[] args){
        int[] nums={5,3,4,6,5,3,1};
        Stack<Integer> st=new Stack<>();
        for(int num : nums){
            if(!st.isEmpty() && st.peek()<num){
                st.pop();
            }
            st.push(num);
        }
        System.out.println(st);
    }
}

