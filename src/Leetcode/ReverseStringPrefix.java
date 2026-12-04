package Leetcode;

public class ReverseStringPrefix {
    public String reversePrefix(String s, int k) {
        char[] ch=s.toCharArray();
        int i=0;
        int j=k-1;
        while(i<j){
            char temp=ch[i];
            ch[i]=ch[j];
            ch[j]=temp;
            j--;
            i++;
        }
        StringBuilder ans=new StringBuilder();
        for(char c : ch){
            ans.append(c);
        }
        return ans.toString();
    }
    public static void main(String[] args){
        ReverseStringPrefix obj=new ReverseStringPrefix();
        String str="abcd";
        int k=2;
        System.out.println(obj.reversePrefix(str,k));
    }
}
