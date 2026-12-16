class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        prefix[0]=1;
        for(int i=1;i<n;i++){
            if(nums[i]>=nums[i-1]){
                prefix[i]=prefix[i-1]+1;
            }
            else{
                prefix[i]=1;
            }
        }
        int[] suffix = new int[n];
        suffix[n-1]=1;
        for(int i=n-2;i>=0;i--){
            if(nums[i]<=nums[i+1]){
                suffix[i]=suffix[i+1]+1;
            }
            else{
                suffix[i]=1;
            }
        }
        int max=1;
        for(int i=0;i<n;i++){
            int a=i>0?prefix[i-1]:0;
            int b=i<n-1?suffix[i+1]:0;
            if(i>0 && i+1<n && nums[i-1]>nums[i+1]){
                max=Math.max(max,Math.max(a+1,b+1));
            }
            else{
                max=Math.max(a+1+b,max);
            }
        }
        return max;
    }
}