class Solution {
    public int minSubArrayLen(int target, int[] nums) {

       int right=0;
       int left=0;
       int n=nums.length;
       int curlen=n+1;
       int minlen=n+1;
       int cursum=0;
       for(right =0;right<n;right++){
        cursum+=nums[right];
        while(cursum>=target){
            cursum-=nums[left++];
            curlen=right-left+1;
        }
        curlen++;
        minlen=Math.min(curlen,minlen);
       }
       if(minlen==n+1){
        return 0;
       }
       return minlen; 
    }
}