class Solution {
    public int largestAltitude(int[] gain) {
        int max=0;
        int hieght=0;
        for(int i=0;i<gain.length;i++){
        hieght+=gain[i];
        if(max<hieght){
            max=hieght;
        }
        }
        return max;
    }
}