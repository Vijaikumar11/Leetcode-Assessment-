class Solution {
    int[] parent;
    int find(int x){
        if(parent[x]!=x) parent[x]=find(parent[x]);
        return parent[x];
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
    int n=s.length();
    parent=new int[n];
    for(int i=0;i<n;i++) parent[i]=i;
    for(List<Integer>p:pairs){
        int a=find(p.get(0)),b=find(p.get(1));
        if(a!=b) parent[a]=b;
    }
    Map<Integer,List<Integer>> groups=new HashMap<>();
    for(int i=0;i<n;i++) {
        groups.computeIfAbsent(find(i),k-> new ArrayList<>()).add(i);
    }       
    char[] res=new char[n];
    for(List<Integer>idx: groups.values()){
        char[] chars=new char[idx.size()];
    for(int i=0;i<idx.size();i++)chars[i]=s.charAt(idx.get(i));
    Arrays.sort(chars);
    for(int i=0;i<idx.size();i++) res[idx.get(i)]=chars[i];
    }
    return new String(res);
    }
}