class Solution {
    public String longestCommonPrefix(String[] strs) {
        int n = strs.length;
        String first = strs[0];
        int m = first.length();
        
        for(int i = 0; i < m; i++){
            char ch = first.charAt(i);
            for(int j = 0; j < n; j++){
                if(i >= strs[j].length() || strs[j].charAt(i) != ch){
                    return first.substring(0,i);
                }
            }
        }
        return first;
    }
}