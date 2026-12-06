
class Solution {
    List<Integer> result=new ArrayList<>();
    Map<Integer,List<Integer>> adj=new HashMap<>();
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer,Integer> degree =new HashMap<>();
        for(int[] pair:pairs) {
            int u=pair[0];
            int v=pair[1];
            adj.computeIfAbsent(u,k->new ArrayList<>()).add(v);
            degree.put(u,degree.getOrDefault(u,0)+1);
            degree.put(v,degree.getOrDefault(v,0)-1);
        }
        int start=pairs[0][0];
        for(int node:degree.keySet()){
            if(degree.get(node)==1) {
                start=node;
                break;
            }
        }
        dfs(start);
        Collections.reverse(result);
        int[][] ans=new int[pairs.length][2];
        for(int i=0;i<pairs.length;i++){
            ans[i][0]=result.get(i);
            ans[i][1]=result.get(i+1);
        }
        return ans;
    }
    public void dfs(int node){
        List<Integer> neighbors=adj.get(node);
        while(neighbors!=null&&!neighbors.isEmpty()){
            int next=neighbors.remove(neighbors.size()-1);
            dfs(next);
        }
        result.add(node);
    }
}
