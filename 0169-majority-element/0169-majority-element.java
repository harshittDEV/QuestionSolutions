class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer,Integer>m=new HashMap<>();
        int max=nums.length/2;
        for(int i=0;i<nums.length;i++){
            int count=m.getOrDefault(nums[i],0)+1;
            m.put(nums[i],count);
           if(count>max){
            return nums[i];
           }
        }
        return -1;
    }
}