class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;
        if(n == 1) return gas[0] - cost[0] >= 0 ? 0 : -1;
        int remain = 0;
        for(int i=0;i<n;i++){
            remain = gas[i] - cost[i];
            if(remain <= 0) continue;
            int index = i;
            for(int j=0;j<n;j++){
                remain += gas[(i + j + 1) % n] - cost[(i + j + 1) % n];
                if(remain < 0) {
                    index = -1;
                    break;
                }
            }
            if(remain >= 0 && index != -1) return index;
        }
        return -1;
    }
}