class Solution {
    public int[] bfs(int[][] land,int i,int j){
        Queue<int[]> q = new ArrayDeque<>();
        int n = land.length;
        int m = land[0].length;
        int[] sc=new int[]{i,j};
        q.add(new int[]{i,j});
        int[][] directions=new int[][]{{1,0},{0,1},{0,-1},{-1,0}};
        while(!q.isEmpty()){
            int[] row=q.poll();
            int r = row[0];
            int c=row[1];
            for(int[] direction:directions){
                int rd=r+direction[0];
                int cd=c+direction[1];
                if(rd>=0 && rd<n && cd>=0 &&cd<m){
                    if(land[rd][cd]==1){
                        q.add(new int[]{rd,cd});
                        land[rd][cd]=0;
                        sc[0]=Math.max(sc[0],rd);
                        sc[1]=Math.max(sc[1],cd);
                    }
                }
                
            }
        }
        return sc;
    }
    public int[][] findFarmland(int[][] land) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        int n=land.length;
        int m=land[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(land[i][j]==1){
                    ArrayList<Integer> res = new ArrayList<>();
                    land[i][j]=0;
                    res.add(i);
                    res.add(j);
                    int[] sc= bfs(land,i,j);
                    res.add(sc[0]);
                    res.add(sc[1]);
                    ans.add(res);
                }
            }
        }
        int[][] result = new int[ans.size()][4];
        int i=0;
        for(ArrayList<Integer> row:ans){
            for(int j=0;j<4;j++){
                result[i][j]=row.get(j);
            }
            i++;
        }
        return result;
    }
}