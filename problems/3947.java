class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] cnt = new int[n+1];
        for(int[] item:items){
            cnt[item[0]]++;
        }
        int[] gain=new int[n+1];
        for(int d=1;d<=n;d++){
            for(int m=d;m<=n;m+=d){
                gain[d]+=cnt[m];
            }
             if(gain[d]>0) {
                gain[d]--;
            }
        }
        Arrays.sort(items,(a,b)->Integer.compare(a[1],b[1]));
        int minPrice = items[0][1];
        int ans=0;
        int remaining=budget;
        for(int[] item:items){
            int factor= item[0];
            int price=item[1];
            if(price>=2*minPrice){
                break;
            }
            int copies=gain[factor];
            int bought=Math.min(copies,remaining/price);
            ans+=2*bought;
            remaining-=bought*price;
        }
        ans+=remaining/minPrice;
        return ans;
    }
}