class Solution {
    public int wateringPlants(int[] plants, int capacity) {
        int full=capacity;
        int count=0;
        for(int i=0;i<plants.length;i++){
            if(plants[i]>full){
                full=capacity;
                count+=2*i;
            }
                full-=plants[i];
                count++;
            

        }
        return count;
    }
}