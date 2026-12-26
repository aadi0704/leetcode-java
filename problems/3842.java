class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        HashSet<Integer> st = new HashSet<>();
        for(int bulb:bulbs){
            if(st.contains(bulb)){
                st.remove(bulb);
            }
            else{
                st.add(bulb);
            }
        }
        for(int bulb:st){
            ans.add(bulb);
        }
        Collections.sort(ans);
        return ans;
    }
}