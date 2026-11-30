class Solution {
    public int[] productExceptSelf(int[] nums) {
        int zeroCount = 0;
        double mul = 1;
        for(int i=0;i<nums.length;i++){
            if(nums[i] == 0) {
                zeroCount++;
                continue;
            }
            mul *= nums[i];
        }
        for(int i=0;i<nums.length;i++){
            if(zeroCount > 1) nums[i] = 0;
            else if(zeroCount == 1){
                if(nums[i] == 0){
                    nums[i] = (int)mul;
                }else {
                    nums[i] = 0;
                }
            }else {
                nums[i] = (int)(mul / nums[i]);
            }
        }
        return nums;
    }
}