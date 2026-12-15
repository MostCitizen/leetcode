public class Solution {
    public bool IsValidSudoku(char[][] board) {
        for(int i=0;i<9;i++){
            bool isResult = IsValidBox(board, i);
            if(!IsValidBox(board, i) || !IsValidRow(board, i) || !IsValidCol(board, i)) return false;
        }
        return true;
    }

    private bool IsValidBox(char[][] board, int boxIndex){
        int[] arr = new int[10];
        int row = boxIndex / 3 * 3;
        int col = boxIndex % 3 * 3;
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                int rowIndex = i + row;
                int colIndex = j + col;
                if(board[rowIndex][colIndex] == '.') continue;
                int num = board[rowIndex][colIndex]-'0';
                arr[num]++;
                if(arr[num] > 1){
                    return false;
                }
            }
        }
        return true;
    }

    private bool IsValidRow(char[][] board, int row){
        int[] arr = new int[10];
        for(int i=0;i<9;i++){
            if(board[row][i] == '.') continue;
            int num = board[row][i] - '0';
            arr[num]++;
            if(arr[num] > 1) return false;
        }
        return true;
    }

    private bool IsValidCol(char[][] board, int col){
        int[] arr = new int[10];
        for(int i=0;i<9;i++){
            if(board[i][col] == '.') continue;
            int num = board[i][col] - '0';
            arr[num]++;
            if(arr[num] > 1) return false;
        }
        return true;
    }
}