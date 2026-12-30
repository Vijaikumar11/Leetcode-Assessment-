import java.util.Scanner;
import java.util.Map;
class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer>countMap=new HashMap<>();
        for(String str:arr){
            countMap.put(str,countMap.getOrDefault(str,0)+1);
        }
        for(String str:arr){
            if(countMap.get(str)==1){
                k--;
                if(k==0){
                    return str;
                }
            }
        }
        return "";
    }
}