class Solution {
    public long appealSum(String s) {
        int[] count = new int[26];
        Arrays.fill(count,-1);
        int n = s.length();
        long ans =0;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            int index = ch-'a';
            count[index]=i;
            for(int j=0;j<26;j++){
                if(count[j]!=-1){
                    ans+=count[j]+1;
                }
            }
        }
        return ans;
    }
}