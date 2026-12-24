class Solution {
    public int[] numberGame(int[] nums) {
        int n=nums.length;
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(nums[i]>nums[j])
                {
                    int temp=nums[i];
                    nums[i]=nums[j];
                    nums[j]=temp;
                }
            }
        }
        for(int i=0;i<n;i++)
        {
            if(i%2==0)
            {
                arr[i]=nums[i+1];
            }
            else
            {
                arr[i]=nums[i-1];
            }
        }
        return arr;
    }
}