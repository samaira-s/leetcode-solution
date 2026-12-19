class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        // declaring a set
      Set<Integer> set = new HashSet<>();
  int right =0;
  int left=0;
  long currsum=0;
  long maxsum=0;
  for(right=0;right<nums.length;right++){
  while(set.contains(nums[right]) || set.size()==k){
    set.remove(nums[left]);
    currsum-=nums[left++];
  }
    set.add(nums[right]);
  currsum+=nums[right];

  if(set.size()==k){
  maxsum=Math.max(maxsum,currsum);}
 } return maxsum;}
    }