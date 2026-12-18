class Solution {
public:
    vector<int> spiralOrder(vector<vector<int>>& matrix) {
        int m = matrix.size();
        int n = matrix[0].size();
        vector<int> res;
        int x = 0, y = 0;
        int dx = 1, dy = 0;
        for(int i=0;i<m*n;i++){
            res.push_back(matrix[y][x]);
            matrix[y][x] = 101;
            if(!(0 <= x + dx && x + dx < n && 0 <= y + dy && y + dy < m) || matrix[y+dy][x+dx] == 101){
                int temp = dx;
                dx = -dy;
                dy = temp;
            }
            x += dx;
            y += dy;
        }
        return res;
    }
};