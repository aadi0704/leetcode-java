class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> hmap=new HashMap<>();
        for(char ch:s.toCharArray()){
            hmap.put(ch,hmap.getOrDefault(ch,0)+1);
        }
        int unique=hmap.size();
        int[] counts=new int[unique];
        int i=0;
        for(int num:hmap.values()){
            counts[i]=num;
            i++;
        }
        Arrays.sort(counts);
        int d=unique-k;
        if(d<=0) return 0;
        i=0;
        int ans=0;
        for(i=0;i<d;i++){
            ans+=counts[i];
        }
        return ans;

    }
}