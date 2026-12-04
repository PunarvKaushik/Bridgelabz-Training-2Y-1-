package Leetcode;

public class JewelsAndStones {
    public int numJewelsInStones(String jewels, String stones) {
        int count=0;
        char[] j=new char[jewels.length()];
        for(int i=0;i<jewels.length();i++){
            j[i]=jewels.charAt(i);
        }
        for(int i=0;i<stones.length();i++){
            for(int k=0;k<jewels.length();k++){
                if(stones.charAt(i)==j[k]){
                    count++;
                }
            }
        }
        return count;
    }
    public static void main(String[] args){
        JewelsAndStones obj=new JewelsAndStones();
        String jewels="aA";
        String stones="aAAbbbb";
        System.out.println(obj.numJewelsInStones(jewels,stones));
    }
}
