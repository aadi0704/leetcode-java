class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n=s.length();
        int m=t.length();
        if(n>m) return false;
        int[] pre=new int[n];
        int[] suf=new int[n];
        Arrays.fill(pre,-1);
        Arrays.fill(suf,-1);
        int j=0;
        for(int i=0;i<n;i++){
            while(j<m&&s.charAt(i)!=t.charAt(j)){
                j++;
            }
            if(j<m){
                pre[i]=j;
                j++;
            }else{
                break;
            }
        }
        j=m-1;
        for(int i=n-1;i>=0;i--){
            while(j>=0&&s.charAt(i)!=t.charAt(j)){
                j--;
            }
            if(j>=0){
                suf[i]=j;
                j--;
            }else{
                break;
            }
        }
        for(int i=0;i<n;i++){
            int left=(i==0)?-1:pre[i-1];
            int right=(i==n-1)?m:suf[i+1];
            if((left!=-1||i==0)&&(right!=-1||i==n-1)){
                if(left+1<right){
                    return true;
                }
            }
        }
        return false;
    }
}
