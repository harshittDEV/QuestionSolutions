class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        Arrays.sort(arr2);
         Arrays.sort(arr1);
        int count=0;
        for(int i=0;i<arr1.length;i++){
            int low=0;
            int high=arr2.length;
            while(low<high){
                int mid=low+(high-low)/2;
                if(arr1[i]<arr2[mid]){
                    high=mid;

                }else{
                    low=mid+1;
                }
            }
            boolean isvalid=true;
            if(low<arr2.length && Math.abs(arr2[low]-arr1[i])<=d){
                isvalid=false;
            }
            if(low>0 && Math.abs(arr2[low-1]-arr1[i])<=d){
                isvalid=false;
            }
            if(isvalid){
                count++;
            }
        }
        return count;
    }
}