class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
    for(int i=0;i<n;i++){
        if(group[i]==-1) group[i]=m++;
    }    
    List<Integer>[] itemGraph=new ArrayList[n];
    List<Integer>[] groupGraph=new ArrayList[m];
    for(int i=0;i<n;i++)itemGraph[i]=new ArrayList<>();
    for(int i=0;i<m;i++)groupGraph[i]=new ArrayList<>();
    int [] itemIn=new int[n];
    int [] groupIn=new int[m];
    for(int i=0;i<n;i++){
        for(int prev : beforeItems.get(i)){
            itemGraph[prev].add(i);
            itemIn[i]++;
            if(group[prev]!=group[i]){
                groupGraph[group[prev]].add(group[i]);
                groupIn[group[i]]++;
            }
        }
    }  
    List<Integer> itemOrder=topoSort(itemGraph, itemIn,n);
    List<Integer> groupOrder=topoSort(groupGraph,
    groupIn,m);
    if(itemOrder.isEmpty()||  groupOrder.isEmpty())
     return new int[0];
    List<Integer>[] groupItems=new ArrayList[m];
    for(int i=0;i<m;i++) groupItems[i]=new ArrayList<>();
    for(int item: itemOrder) groupItems[group[item]].add(item);
    int[] res=new int[n];
    int idx=0;
    for(int g:groupOrder){
        for(int item: groupItems[g]) res[idx++]=item;
    }
    return res;
    }
    private List<Integer> topoSort(List<Integer>[] graph,int[] indegree, int size){
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<size;i++){
            if(indegree[i]==0) q.offer(i);
        }
        List<Integer> order=new ArrayList<>();
        while(!q.isEmpty()){
            int cur=q.poll();
            order.add(cur);
            for(int next: graph[cur]){
                if(--indegree[next]==0) q.offer(next);
            }
        }
        return order.size()==size? order:new ArrayList<>();
    }
}