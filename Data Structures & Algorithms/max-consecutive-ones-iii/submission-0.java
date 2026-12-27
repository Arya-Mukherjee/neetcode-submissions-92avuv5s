class Solution {
    public int longestOnes(int[] nums, int k) {
        int start = 0, maxLen = 0, zeros = 0;
        for(int end = 0 ; end < nums.length;end++){
            if(nums[end] == 0)
                zeros++;
            while(zeros>k){
                if(nums[start] == 0)
                    zeros--;
                start++;
            }
            maxLen = Math.max(maxLen, end - start + 1);
        }
        return maxLen;
    }
}