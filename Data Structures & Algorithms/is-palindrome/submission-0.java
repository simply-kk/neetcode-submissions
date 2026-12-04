class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        int lo = 0;
        int hi = n - 1;
        s = s.toLowerCase();

        while(lo <= hi){
            char c1 = s.charAt(lo);
            char c2 = s.charAt(hi);
            // ignore alphanumeric
            if(!Character.isLetterOrDigit(c1)){
                lo++;
            }else if(!Character.isLetterOrDigit(c2)){
                hi--;
            }else if(c1 != c2){
                return false;
            }else{
                lo++;
                hi--;
            }
        }
        return true;
    }
}
