class Solution {
public:
    long long maxProduct(vector<int>& nums) {
        sort(nums.begin(), nums.end());
        int n = nums.size();
        long long first = abs((long long)nums[0] * nums[1]);
        long long second = abs((long long)nums[0] * nums[n-1]);
        long long third = abs((long long)nums[n-1] * nums[n-2]);
        long long res = max({first, second, third});
        return res * 100000;
    }
};