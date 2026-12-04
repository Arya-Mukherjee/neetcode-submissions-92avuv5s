class Solution {
    public int subarraySum(int[] nums, int k) {
        int s = 0;
        int count = 0;

        while(s<nums.length){
            int e=s;
            int sum = 0;
            while(e<nums.length){
                sum+=nums[e];
                if(sum==k)
                    count++;
                e++;
            }
            s++;
        }
        return count;
    }
}