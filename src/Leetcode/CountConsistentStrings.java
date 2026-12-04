package Leetcode;

public class CountConsistentStrings {
    public int countConsistentStrings(String allowed, String[] words) {
        int[] f = new int[26];
        for (char c : allowed.toCharArray()) {
            f[c - 'a']++;
        }
        int ans = 0;
        for (String s : words) {
            for (int i : s.toCharArray()) {
                if (f[i - 'a'] == 0) {
                    ans++;
                    break;
                }
            }
        }
        return words.length - ans;
    }
    public static void main(String[] args){
        CountConsistentStrings obj=new CountConsistentStrings();
        String allowed = "ab";
        String[] words = {"ad","bd","aaab","baa","badab"};
        System.out.println(obj.countConsistentStrings(allowed,words));
    }
}
