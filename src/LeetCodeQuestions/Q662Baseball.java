package LeetCodeQuestions;

import java.util.*;

public class Q662Baseball {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
        String[] str=new String[n];
        for(int i=0;i<n;i++){
            str[i]=sc.next();
        }
        Q662Baseball obj=new Q662Baseball();
        int ans=obj.calPoints(str);
        System.out.println(ans);
    }
    public int calPoints(String[] operations) {
        int totalSum=0;
        Stack<Integer> st=new Stack<>();
        for(String ch : operations){
            if(ch.equals("+")){
                int value1=st.pop();
                int value2=st.peek();
                int newValue=value1+value2;
                st.push(value1);
                st.push(newValue);
            }
            else if(ch.equals("D")){
                st.push(2*st.peek());
            }
            else if(ch.equals("C")){
                st.pop();
            }
            else{
                st.push(Integer.parseInt(ch));
            }
        }
        while(!st.isEmpty()){
            totalSum+=st.pop();
        }
        return totalSum;
    }
}
