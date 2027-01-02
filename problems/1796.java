class Solution {
    public int secondHighest(String s) {
       Set<Character> set=new HashSet<>();
       for(char ch:s.toCharArray()){
        if(Character.isDigit(ch)){
            set.add(ch);
        }
       } 
       if(set.size()<2){
        return -1;
       }
       List<Integer> arr=new ArrayList<>();
       for(char ch:set){
        arr.add(ch-'0');
       }
       Collections.sort(arr);
       return arr.get(arr.size()-2);
    }
}