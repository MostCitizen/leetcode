class Solution {
public:
    vector<int> arrayChange(vector<int>& nums, vector<vector<int>>& operations) {
        int pos[1000001];
        for(int i=0;i<nums.size();i++){
            pos[nums[i]] = i;
        }
        for(int i=0;i<operations.size();i++){
            int index = pos[operations[i][0]];
            nums[index] = operations[i][1];
            pos[operations[i][1]] = index;
        }
        return nums;
    }
};