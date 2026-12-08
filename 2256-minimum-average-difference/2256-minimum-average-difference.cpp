class Solution {
public:
    int minimumAverageDifference(vector<int>& nums) {
        int n = nums.size();
        double leftSum = 0, rightSum = 0;
        for(int i=0;i<n;i++){
            rightSum += nums[i];
        }
        int m = INT_MAX;
        int index = 0;
        for(int i=0;i<n;i++){
            leftSum += nums[i];
            rightSum -= nums[i];
            int avg = 0;
            if(n-i-1 == 0){
                avg = abs(leftSum / (i+1));
            }else {
                avg = abs(int(leftSum / (i+1)) - (int)(rightSum / (n-i-1)));
            }
            if(avg < m){
                m = avg;
                index = i;
            }
        }
        return index;
    }
};