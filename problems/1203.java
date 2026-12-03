class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems){
        for(int i=0;i<n;i++) {
            if (group[i]==-1) {
                group[i]=m++;
            }
        }
        int totalGroups = m;
        List<List<Integer>> itemGraph=new ArrayList<>();
        List<List<Integer>> groupGraph=new ArrayList<>();
        for(int i=0;i<n;i++){
            itemGraph.add(new ArrayList<>());
        }
        for(int i=0;i<totalGroups;i++) {
            groupGraph.add(new ArrayList<>());
        }
        int[] itemIndegree=new int[n];
        int[] groupIndegree=new int[totalGroups];
        for(int i=0;i<n;i++){
            for(int prev:beforeItems.get(i)){
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;
                int prevGroup=group[prev];
                int currGroup=group[i];
                if (prevGroup!=currGroup) {
                    groupGraph.get(prevGroup).add(currGroup);
                    groupIndegree[currGroup]++;
                }
            }
        }
        List<Integer> groupOrder=topoSort(groupGraph,groupIndegree);
        if (groupOrder.size()!=totalGroups) {
            return new int[0];
        }
        List<Integer> itemOrder=topoSort(itemGraph,itemIndegree);
        if(itemOrder.size()!=n) {
            return new int[0];
        }
        List<List<Integer>> groupItems=new ArrayList<>();
        for(int i=0;i<totalGroups;i++) {
            groupItems.add(new ArrayList<>());
        }
        for(int item:itemOrder) {
            groupItems.get(group[item]).add(item);
        }
        int[] ans=new int[n];
        int index=0;
        for(int g:groupOrder) {
            for(int item:groupItems.get(g)) {
                ans[index++]=item;
            }
        }
        return ans;
    }
    public List<Integer> topoSort(List<List<Integer>> graph,int[] indegree){
        Queue<Integer> queue =new LinkedList<>();
        List<Integer> result = new ArrayList<>();
        for(int i=0;i<indegree.length;i++) {
            if(indegree[i]==0) {
                queue.offer(i);
            }
        }
        while(!queue.isEmpty()) {
            int node=queue.poll();
            result.add(node);
            for(int neighbour:graph.get(node)) {
                indegree[neighbour]--;
                if(indegree[neighbour]==0) {
                    queue.offer(neighbour);
                }
            }
        }
        return result;
    }
}
