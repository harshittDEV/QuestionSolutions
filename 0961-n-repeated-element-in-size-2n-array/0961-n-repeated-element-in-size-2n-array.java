class Solution {
    public int repeatedNTimes(int[] nums) {
        int n=nums.length/2;
        Arrays.sort(nums);
        boolean x=true;
        while(x){
       if(nums[n]==nums[n+1]){
        x=false;
        return nums[n];
         }
       else{
        n=n-1;
    }
  }
        return -1;
        }
}