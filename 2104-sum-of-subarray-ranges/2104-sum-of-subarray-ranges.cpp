class Solution {
public:
    long long subArrayRanges(vector<int>& nums) {
        int n = nums.size();
        long long res = 0;
        for(int left=0;left<n;left++){
            int low = nums[left], high = nums[left];
            for(int right = left+1;right<n;right++){
                low = min(low, nums[right]);
                high = max(high, nums[right]);
                res += (long long)high - low;
            }
        }
        return res;
    }
};