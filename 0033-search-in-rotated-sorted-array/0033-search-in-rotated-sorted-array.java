class Solution {
    public int search(int[] nums, int target) {
    
    int right=nums.length-1;
    int left=0;
    int mod=0;
    while(right>=left){
        mod=left+(right-left)/2;
        if(nums[mod]==target){
            return mod;
        }
        else if(nums[mod]>=nums[left]){
            if(nums[mod]>=target && nums[left]<=target){
                right=mod-1;
            }
            else{
                left=mod+1;
            }
        }
        else{ if(nums[mod]<=target && target<=nums[right]){
            left=mod+1;
        }
        else{
            right=mod-1;
        }
        }
        
        }
        return -1;
    }
    }
