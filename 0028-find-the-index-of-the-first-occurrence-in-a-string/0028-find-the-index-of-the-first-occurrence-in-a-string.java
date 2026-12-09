class Solution {
    public int strStr(String haystack, String needle) {
        List<Integer> indexList = new ArrayList<>();
        for(int i=0;i<haystack.length();i++){
            if(haystack.charAt(i) == needle.charAt(0)){
                indexList.add(i);
            }
        }
        for(int i=0;i<indexList.size();i++){
            int start = indexList.get(i);
            int index = 0;
            for(int j=start;j<haystack.length();j++){
                if(haystack.charAt(j) != needle.charAt(index)){
                    break;
                }
                index++;
                if(index == needle.length()) return start;
            }
        }
        return -1;
    }
}