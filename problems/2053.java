class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashSet<String> st=new LinkedHashSet<>();
        LinkedHashSet<String> st2=new LinkedHashSet<>();
        for(String ch:arr){
            if(st2.contains(ch)) st.remove(ch);
            else{
                st.add(ch);
                st2.add(ch);
            } 
        }
        for(String ch:st){
            k--;
            if(k==0) return ch;
        }
        return "";
        
    }
}