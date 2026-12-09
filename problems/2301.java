class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = s.length();
        int n =sub.length();
        if(m<n) return false;
        HashSet<String> st = new HashSet<>();
        for(int i=0;i<=m-n;i++){
            st.add(s.substring(i,i+n));
        }
        for(String word:st){
            boolean valid=true;
            for(int i=0;i<n;i++){
                boolean isFound=false;
                if(word.charAt(i)==sub.charAt(i)){
                    isFound=true;
                    continue;
                }
                for(char[] map:mappings){
                    if(map[0]==sub.charAt(i) && map[1]==word.charAt(i)){
                        isFound=true;
                        break;
                    }
                }
                if(!isFound){
                    valid=false;
                    break;
                }
            }
            if(valid) return true;
        }
        return false;

    }
}