class Solution {
    public int minimumAverageDifference(int[] nums) {
        long min = Integer.MAX_VALUE;
        int ans = 0;
        long total=0;
        int n = nums.length;
        for(int num:nums) total+=num;
        long left = 0;
        for(int i=0;i<n;i++){
            left +=nums[i];
            total-=nums[i];
            long val = Math.abs(left/(i+1)-total/(i==n-1?1:n-i-1));
            if(val<min){
                min=val;
                ans=i;
            }
        }
        return ans;
    }
}