class Solution {
    public boolean isPalindrome(String s) {
        int left=0;
        String ss =s.replaceAll("\\s+", "").toLowerCase();
        int right= ss.length()-1; 
        while(left< right){
             while (left < right && !alphaNum(ss.charAt(left))) {
                left++;
            }
            while (right > left && !alphaNum(ss.charAt(right))) {
                right--;
            }
            if(ss.charAt(left)!= ss.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public boolean alphaNum(char c) {
        return (c >= 'A' && c <= 'Z' ||
                c >= 'a' && c <= 'z' ||
                c >= '0' && c <= '9');
    }
}
