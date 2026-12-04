package Leetcode;

public class FindMostFrequentVowelAndConsonant {
    public int maxFreqSum(String s) {
        int[] f=new int[26];
        for(char x : s.toCharArray()){
            f[x-'a']++;
        }
        int max1=0;
        int max2=0;
        for(char c : s.toCharArray()){
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'){
                if(f[c-'a']>max1){
                    max1=f[c-'a'];
                }
            }
            else{
                if(f[c-'a']>max2){
                    max2=f[c-'a'];
                }
            }
        }
        return max1+max2;
    }
    public static void main(String[] args) {
        FindMostFrequentVowelAndConsonant obj=new FindMostFrequentVowelAndConsonant();
        String s="successes";
        System.out.println(obj.maxFreqSum(s));
    }
    }
