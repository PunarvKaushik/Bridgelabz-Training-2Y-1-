package LeetCodeQuestions;

import java.util.*;

public class Q1598CrawlerLogFolder {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
        String[] s =new String[n];
        for(int i=0;i<n;i++){
            s[i]=sc.next();
        }
        Q1598CrawlerLogFolder obj=new Q1598CrawlerLogFolder();
        int ans=obj.minOperations(s);
        System.out.println(ans);

    }
    public int minOperations(String[] logs) {
        Stack<String> st=new Stack<>();
        for(String str : logs){
            if(str.equals("../")){
                if(st.isEmpty()){
                    continue;
                }
                st.pop();
            }
            else if(str.equals("./")){
                continue;
            }
            else if(str.equals("x/")){
                while(st.peek()!=str){
                    st.pop();
                }
            }
            else{
                st.push(str);
            }
        }
        return st.size();
    }
}
