class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        Map<Character, Integer> map = new HashMap<>();
        int left = 0;
        int count = 0;
        int res = 0;

        for(int right=0;right<n;right++){
            char c = s.charAt(right);
            map.put(c, map.getOrDefault(c, 0) + 1);
            count++;
            if(map.get(c) > 1){
                res = Math.max(res, count-1);
            }
            while(left < right && map.get(c) > 1){
                map.put(s.charAt(left), map.get(s.charAt(left)) - 1);
                left++;
                count--;
            }
        }
        return Math.max(res, count);
    }
}