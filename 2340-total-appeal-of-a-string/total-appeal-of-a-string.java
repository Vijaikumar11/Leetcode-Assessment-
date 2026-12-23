import java.util.Arrays;
class Solution {
    public long appealSum(String s) {
        int n=s.length();
        long totalAppeal=0;
        int[] lastPos=new int[26];
        Arrays.fill(lastPos,-1);
        for(int i=0;i<n;i++){
            int ch=s.charAt(i)-'a';
            long leftChoices=i-lastPos[ch];
            long rightChoices=n-i;
            totalAppeal+=leftChoices*rightChoices;
            lastPos[ch]=i;
                    }
                    return totalAppeal;
    }
}