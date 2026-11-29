class Solution {
    public class Disjoint{
        public int[] parent;
        Disjoint(int n){
            parent = new int[n];
            Arrays.fill(parent,-1);
        }

        public int find(int node){
            if(parent[node]<0){
                return node;
            }
            parent[node] = find(parent[node]);
            return parent[node];
        }

        public void unionSize(int a,int b){
            int aParent = find(a);
            int bParent = find(b);
            if(aParent == bParent) return;
            if(parent[aParent]<parent[bParent]){
                int temp = parent[bParent];
                parent[bParent] = aParent;
                parent[aParent]+=temp;
            }
            else{
                int temp = parent[aParent];
                parent[aParent] = bParent;
                parent[bParent]+=temp;
            }
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        Disjoint dset = new Disjoint(n);
        boolean[] result=new boolean[requests.length];
        for(int i=0;i<requests.length;i++){
            int[] request=requests[i];
            int x = request[0];
            int y = request[1];
            int rootX=dset.find(x);
            int rootY=dset.find(y);
            if(rootX==rootY){
                result[i]=true;
                continue;
            }
            boolean canMerge=true;
            for(int[] restriction:restrictions){
                int u = restriction[0];
                int v = restriction[1];
                int rootU=dset.find(u);
                int rootV=dset.find(v);
                if(rootU==rootX&&rootY==rootV || rootU==rootY&&rootX==rootV){
                    canMerge=false;
                    break;
                }
            }
            if(canMerge){
                dset.unionSize(x,y);
                result[i]=true;
            }
            else{
                result[i]=false;
            }
        }
        return result;
    }
}