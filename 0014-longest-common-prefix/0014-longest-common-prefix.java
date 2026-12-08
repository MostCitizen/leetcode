class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        int n = strs.length;
        if(n == 1) return strs[0];
        String prefix = "";
        int len = strs[0].length() < strs[n-1].length() ? strs[0].length() : strs[n-1].length();
        for(int i=0;i<len;i++){
            if(strs[0].charAt(i) != strs[n-1].charAt(i)) break;
            prefix += strs[0].charAt(i);
        }
        return prefix;
    }
}