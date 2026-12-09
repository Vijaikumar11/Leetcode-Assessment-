class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
     boolean[][] canReplace=new boolean[128][128];
     for(char[] map:mappings){
        canReplace[map[0]][map[1]]=true;
     }   
     int n=s.length();
     int m=sub.length();
     for(int i=0;i<=n-m;i++){
        boolean isMatch=true;
        for(int j=0;j<m;j++){
            char subChar=sub.charAt(j);
            char sChar=s.charAt(i+j);
            if(subChar!=sChar&&!canReplace[subChar][sChar]){
                isMatch=false;
                break;
            }
        }
        if(isMatch){
            return true;
        }
     }
     return false;
    }
}