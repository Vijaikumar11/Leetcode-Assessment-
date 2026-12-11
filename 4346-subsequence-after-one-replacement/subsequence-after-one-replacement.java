class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m=s.length();
        int n=t.length();
        if(m>n){
            return false;
        }
        int[] pref=new int[m+1];
        pref[0]=-1;
        int j=0;
        for(int i=0;i<m;i++){
            while(j<n&&t.charAt(j)!=s.charAt(i)){
                j++;
            }
            if(j<n){
                pref[i+1]=j;
                j++;
            }
            else{
                pref[i+1]=n;
            }
        }
        if(pref[m]<n){
            return true;
        }
        int[] suff=new int[m+1];
        suff[m]=n;
        j=n-1;
        for(int i=m-1;i>=0;i--){
            while(j>=0&&t.charAt(j)!=s.charAt(i)){
                j--;
            }
            if(j>=0){
                suff[i]=j;
                j--;
            }
            else{
                suff[i]=-1;
            }
        }
        for(int i=0;i<m;i++){
            int leftEnd=pref[i];
            int rightStart=suff[i+1];
            if(leftEnd<n&&rightStart>-1&& leftEnd+1<rightStart){
                return true;
            }
        }
        return false;
    }
}