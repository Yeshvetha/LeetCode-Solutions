
class Solution {
    public void nextPermutation(int[] nums) {
        int index=-1;
        int n=nums.length;
        for(int i=n-1;i>0;i--){
            if(nums[i]>nums[i-1]){
                index=i-1;
                break;
            }
        }
        if(index==-1){
            reverse(nums,0,n-1);
            return;
        }
        int pos=0;
        for(int i=index+1;i<n;i++){
            if(nums[i]>nums[index]){
                pos=i;
            }
        }
        int temp=nums[index];
        nums[index]=nums[pos];
        nums[pos]=temp;
        reverse(nums,index+1,n-1);
    }
    public static void reverse(int[] nums,int start,int end){
        while(start<end){
            int temp=nums[start];
            nums[start]=nums[end];
            nums[end]=temp;
            start++;
            end--;
        }
    }
}
