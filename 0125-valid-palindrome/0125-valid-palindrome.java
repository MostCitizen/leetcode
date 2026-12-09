class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        String lower = "";
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) >= 'a' && s.charAt(i) <= 'z'){
                lower += s.charAt(i);
            }else if(s.charAt(i) >= '0' && s.charAt(i) <= '9'){
                lower += s.charAt(i);
            }
        }
        int left = 0, right = lower.length()-1;
        while(left < right){
            if(lower.charAt(left) != lower.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}