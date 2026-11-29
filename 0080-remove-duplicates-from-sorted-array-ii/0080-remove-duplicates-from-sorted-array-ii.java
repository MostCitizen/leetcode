class Solution {
    public int removeDuplicates(int[] nums) {
        int index = 0;
        boolean isDuplicate = false;
        for(int i=1;i<nums.length;i++){
            if(nums[index] == nums[i]){
                if(!isDuplicate){
                    index++;
                }
                isDuplicate = true;
            }else {
                isDuplicate = false;
                index++;
            }
            nums[index] = nums[i];
        }
        return index+1;
    }
}