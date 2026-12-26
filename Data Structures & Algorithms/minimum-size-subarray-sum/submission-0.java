class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minVal = Integer.MAX_VALUE;
        int start = 0, sum = 0 ;
        for(int e = 0 ; e<nums.length;e++){
            sum+=nums[e];
            while(sum>=target){
                minVal = Math.min(minVal, e-start+1);
                sum-=nums[start];
                start++;
            }
        }
        return minVal==Integer.MAX_VALUE?0:minVal;
    }
}