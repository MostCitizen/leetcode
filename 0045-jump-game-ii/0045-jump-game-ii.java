class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        if(n == 1) return 0;
        int res = 1;
        int index = 1;
        int jump = nums[0];
        while(jump < n-1){
            res++;
            int cur = index;
            int ableJump = jump;
            while(cur <= ableJump){
                if(cur >= n) return res;
                if(jump < nums[cur] + cur){
                    jump = nums[cur] + cur;
                    index = cur;
                }
                cur++;
            }
        }
        return res;
    }
}