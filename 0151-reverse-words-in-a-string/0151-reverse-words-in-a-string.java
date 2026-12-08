class Solution {
    public String reverseWords(String s) {
        String word = "";
        List<String> list = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(word != "" && c == ' '){
                list.add(word);
                word = "";
            }else if(c != ' '){
                word += c;
            }
        }
        if(word != ""){
            list.add(word);
        }
        word = "";
        for(int i=list.size()-1;i>0;i--){
            word += list.get(i) + " ";
        }
        word += list.get(0);
        return word;
    }
}