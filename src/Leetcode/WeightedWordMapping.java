package Leetcode;

public class WeightedWordMapping {
    public String mapWordWeights(String[] words, int[] weights) {
        String str="";
        int check=0;
        for(int i=0;i<words.length;i++){
            for(int j=0;j<words[i].length();j++){
                check+=weights[words[i].charAt(j)-'a'];
            }
            int res=check%26;
            check=0;
            str+=(char)((25-res)+'a');
        }
        return str;
    }
    public static void main(String[] args){
        WeightedWordMapping obj=new WeightedWordMapping();
        String[] words = {"abcd", "def", "xyz"};
        int[] weights={5,3,12,14,1,2,3,2,10,6,6,9,7,8,7,10,8,9,6,9,9,8,3,7,7,2};
        System.out.println(obj.mapWordWeights(words,weights));
    }
}
