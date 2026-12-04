class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int j = 0;
        boolean isOne = true;
        while(i<word1.length() && j<word2.length()) {
            if(isOne) {
                sb.append(word1.charAt(i));
                i++;
                isOne = false;
            } else {
                sb.append(word2.charAt(j));
                j++;
                isOne = true;
            }
        }
        
        if(i < word1.length()) {
            sb.append(word1.substring(i, word1.length()));
        }
        if(j < word2.length()) {
            sb.append(word2.substring(j, word2.length()));
        }
        return sb.toString();
    }
}