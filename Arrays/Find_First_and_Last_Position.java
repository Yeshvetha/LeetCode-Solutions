```java
class Solution {
    public static int findLastOccurence(int[] nums,int target,int low,int high){
        int start=-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]==target){
                start=mid;
                low=mid+1;
            }
            else if(nums[mid]>target){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return start;
    }
    public static int findFirstOccurence(int[] nums,int target,int low,int high){
        int end=-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]==target){
                end=mid;
                high=mid-1;
            }
            else if(nums[mid]>target){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return end;
    }
    public int[] searchRange(int[] nums, int target) {
        int low=0,high=nums.length-1;
        int first_occr=findFirstOccurence(nums,target,low,high);
        int last_occr=findLastOccurence(nums,target,low,high);
        return new int[]{first_occr,last_occr};
    }
}
```
