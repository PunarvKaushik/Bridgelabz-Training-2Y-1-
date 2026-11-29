package LeetCodeQuestions;

import java.util.Scanner;

public class Q1614MaxNestingDepthOfParentheses {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
        Q1614MaxNestingDepthOfParentheses obj=new Q1614MaxNestingDepthOfParentheses();
        int ans=obj.maxDepth(s);
        System.out.println(ans);
    }
    public int maxDepth(String s) {
        int count1=0;
        int count2=0;
        int max=0;
        for(char ch : s.toCharArray()){
            if(ch=='('){
                count1++;
            }
            else if(ch==')'){
                count2++;
            }
            max=Math.max(max,count1-count2);
        }
        return max;
    }
}
