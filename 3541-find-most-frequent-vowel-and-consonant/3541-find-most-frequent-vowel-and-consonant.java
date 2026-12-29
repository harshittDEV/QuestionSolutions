class Solution {
    public int maxFreqSum(String s) {
        Map<Character,Integer> vfreq =new HashMap<>();
         Map<Character,Integer> cfreq =new HashMap<>();
        for(char c:s.toCharArray()){
            if(c=='a' || c=='e'||c=='i'||c=='o'||c=='u'){
                vfreq.put(c,vfreq.getOrDefault(c,0)+1);
            }
            else{
                cfreq.put(c,cfreq.getOrDefault(c,0)+1);
            }
        }
         int maxV = 0;
        int maxC = 0;
        for (int freq : vfreq.values()) {
            maxV = Math.max(maxV, freq);
        }

        for (int freq : cfreq.values()) {
            maxC = Math.max(maxC, freq);
        }

        return maxV + maxC;

    }
}