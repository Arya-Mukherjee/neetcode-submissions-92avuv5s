class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prod = 1, zeroCount = 0;
        int res[] = new int[nums.length];
        for(int i = 0;i<nums.length;i++){
            if(nums[i] == 0)
                zeroCount++;
            else
                prod*=nums[i];
        }
        for(int i = 0; i<nums.length;i++){
            if(zeroCount > 1)   res[i] = 0;
            else if(zeroCount == 1) 
                res[i] = (nums[i]==0)?prod: 0;
            else
                res[i] = prod/nums[i];
        }
        return res;
    }
}  
