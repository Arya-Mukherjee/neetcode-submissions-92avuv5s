class Solution {
    public int maxArea(int[] heights) {
        int left = 0 , right = heights.length-1, maximumArea = Integer.MIN_VALUE;
        while(left<right){
            if(heights[left]>heights[right]){
                maximumArea = Math.max(maximumArea, heights[right] * (right-left));
                right--;
            }
            else if(heights[left]<heights[right]){
                maximumArea = Math.max(maximumArea, heights[left] * (right - left));
                left++;
            }
            else{
                maximumArea = Math.max(maximumArea, heights[left] * (right - left));
                left++;
                right--;
            }
        }
        return maximumArea;
    }
}
