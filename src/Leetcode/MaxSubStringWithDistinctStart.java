package Leetcode;

public class MaxSubStringWithDistinctStart {
    public int maxDistinct(String s) {
        int[] freq=new int[26];
        for(int i=0;i<s.length();i++){
            int letter=s.charAt(i);
            freq[letter-97]++;
        }
        int count=0;
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args){
        MaxSubStringWithDistinctStart obj=new MaxSubStringWithDistinctStart();
        String s = "abab";
        System.out.println(obj.maxDistinct(s));
    }
}
