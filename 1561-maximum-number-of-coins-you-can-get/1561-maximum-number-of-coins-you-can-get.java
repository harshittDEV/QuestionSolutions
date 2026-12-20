class Solution {
    public int maxCoins(int[] piles) {
        Arrays.sort(piles);
        int trip=(piles.length)/3;
        int ans=0;
        for(int i=0;i<trip;i++){
            ans+=piles[piles.length-(2*(i+1))];
        }
        return ans;
    }
}