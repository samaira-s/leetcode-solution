class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);
        int n=nums.length;
        int left=0;
        int sum=0;
        int count=0;
        for(int right=0;right<n;right++){
            sum+=nums[right];
            if(map.containsKey((sum)%k)){
                if(right-map.get(sum%k)>1){
                return true;
            }}
            else{
            map.put(sum%k,right);
            }
        }
        return false;
    }
}