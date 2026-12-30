class Solution {
public:
    string kthDistinct(vector<string>& arr, int k) {
        unordered_map<string, int> distinct;
        vector<string> v;
        for(string s : arr){
            if(!distinct.contains(s)){
                v.push_back(s);
            }
            distinct[s]++;
        }
        int count = 0;
        for(string s : v){
            if(distinct[s] == 1){
                count++;
            }
            if(count == k){
                return s;
            }
        }
        return "";
    }
};