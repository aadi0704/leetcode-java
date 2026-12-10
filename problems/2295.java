class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int[] op:operations){
            int oldV=op[0];
            int newV=op[1];
            int i=map.get(oldV);
            nums[i]=newV;
            map.remove(oldV);
            map.put(newV,i);
        }
        return nums;
    }
}