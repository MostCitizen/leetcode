class Solution {
    public int maxArea(int[] heights) {
        int height = 0;
        int left = 0, right = heights.length-1;
        int m = 0;
        while(left < right){
            int len = right - left;
            height = Math.min(heights[left], heights[right]);
            m = Math.max(m, len * height);
            if(heights[left] < heights[right]){
                left++;
            }else {
                right--;
            }
        }
        return m;
    }
}