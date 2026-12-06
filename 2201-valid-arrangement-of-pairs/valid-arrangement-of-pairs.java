import java.util.*;
class Solution {
    public int[][] validArrangement(int[][] pairs) {
    Map<Integer, Deque<Integer>> graph=new HashMap<>();
    Map<Integer, Integer> degree=new HashMap<>();
    for(int[]p: pairs){
        graph.computeIfAbsent(p[0],k-> new ArrayDeque<>()).add(p[1]);
        degree.merge(p[0],1,Integer::sum);
        degree.merge(p[1],-1,Integer::sum);
    }    
    int start=pairs[0][0];
    for(Map.Entry<Integer,Integer>e:degree.entrySet()){
        if(e.getValue()==1){
            start=e.getKey();
            break;
        }
    }
    List<Integer>path=new ArrayList<>();
    Deque<Integer>stack=new ArrayDeque<>();
    stack.push(start);
    while(!stack.isEmpty()){
        int node=stack.peek();
        Deque<Integer>next=graph.get(node);
        if(next!=null&&!next.isEmpty()){
            stack.push(next.poll());
        }
        else{
            path.add(stack.pop());
        }
            }
             Collections.reverse(path);
             int n=path.size()-1;
             int[][]res=new int[n][2];
             for(int i=0;i<n;i++){
                res[i][0]=path.get(i);
                res[i][1]=path.get(i+1);
             }
             return res;
    }
}