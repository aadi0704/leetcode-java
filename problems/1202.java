class Solution {

    public class Disjoint {
        public int[] parent;
        Disjoint(int n) {
            parent=new int[n];
            Arrays.fill(parent,-1);
        }
        public int find(int node) {
            if (parent[node]<0) {
                return node;
            }
            parent[node]=find(parent[node]);
            return parent[node];
        }
        public void unionSize(int a,int b) {
            int aParent=find(a);
            int bParent=find(b);
            if (aParent==bParent) return;
            if (parent[aParent]<parent[bParent]) {
                int temp =parent[bParent];
                parent[bParent]=aParent;
                parent[aParent]+=temp;
            }
            else {
                int temp=parent[aParent];
                parent[aParent]=bParent;
                parent[bParent]+=temp;
            }
        }
    }

    public String smallestStringWithSwaps(String s,List<List<Integer>> pairs) {
        int n = s.length();
        Disjoint dSet = new Disjoint(n);
        for (List<Integer> pair:pairs) {
            int a=pair.get(0);
            int b=pair.get(1);
            dSet.unionSize(a, b);
        }
        HashMap<Integer, PriorityQueue<Character>> hmap = new HashMap<>();
        for (int i=0;i<n;i++) {
            int parent=dSet.find(i);
            hmap.putIfAbsent(parent, new PriorityQueue<>());
            hmap.get(parent).add(s.charAt(i));
        }
        char[] result=s.toCharArray();
        for (int i=0;i<n;i++) {
            int parent=dSet.find(i);
            result[i]=hmap.get(parent).poll();
        }
        return new String(result);
    }
}