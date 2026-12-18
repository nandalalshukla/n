class Solution {
    public int search(int[] nums, int target) {
        int pivot=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i-1]>nums[i]){
                pivot=i-1;
                break;
            }
        }
        int r1= bs(0,pivot,nums,target);
        int r2=bs(pivot+1,nums.length-1,nums,target);

        if(r1!=-1) return r1;
        return r2;

    }
    private int bs(int low, int high, int[] arr, int target){
        while(low<=high){
            int mid = low+(high-low)/2;
            if(arr[mid]==target){
                return mid;
            }else if(arr[mid]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return -1;
    }
}
