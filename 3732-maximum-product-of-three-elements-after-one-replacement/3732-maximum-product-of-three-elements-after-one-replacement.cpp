class Solution {
public:
    long long maxProduct(vector<int>& nums) {
        int n = nums.size();
        int first = 0, second = 0;
        for(int num : nums){
            int x = abs(num);
            if(x > first){
                second = first;
                first = x;
            }else if(x > second){
                second = x;
            }
        }
        return (long long)first * second * 100000;
    }
};