class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int count = 0;
        int left = 0;
        int sum = 0;
        int res = 100001;

        for(int right=0;right<nums.length;right++){
            sum += nums[right];
            count++;
            if(sum >= target){
                while(left <= right && sum >= target){
                    if(sum >= target){
                        res = Math.min(res, count);
                    }
                    sum -= nums[left++];
                    count--;
                }
            }
        }
        return res == 100001 ? 0 : res;
    }
}