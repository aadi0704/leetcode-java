class Solution {
    public int minLights(int[] lights) {
        int n =lights.length;
        int[] diff=new int[n+1];
        for (int i=0;i<n;i++){
            int v =lights[i];
            if (v>0){
                diff[Math.max(0,i-v)]++;
                diff[(int)Math.min(n, (long)i+v+1)]--;
            }
        }
        int active =0, dark =0, result=0;
        for (int i =0;i<n;i++) {
            active +=diff[i];
            if(active==0){
                dark++;
            } else {
                result+=(dark+2)/3;
                dark=0;
            }
        }
        return result+(dark+2)/3;
    }
}