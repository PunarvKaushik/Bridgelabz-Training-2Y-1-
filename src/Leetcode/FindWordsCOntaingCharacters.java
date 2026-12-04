package Leetcode;
import java.util.*;
public class FindWordsCOntaingCharacters {
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> l=new ArrayList<>();
        for(int i=0;i<words.length;i++){
            for(int j=0;j<words[i].length();j++)
                if(words[i].charAt(j)==x)
                {
                    l.add(i) ;
                    break;
                }
        }
        return l;
    }
    public static void main(String[] args){
        FindWordsCOntaingCharacters obj=new FindWordsCOntaingCharacters();
        String[] str={"abc","bcd","aaaa","cbc"};
        char x = 'a';
        System.out.println(obj.findWordsContaining(str,x));
    }
}
