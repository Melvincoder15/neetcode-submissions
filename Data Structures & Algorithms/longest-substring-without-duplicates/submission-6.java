class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLen = 0;
        ArrayList<Character> list = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            while(list.contains(c)){
                list.remove(0);
            }
            list.add(c);
            maxLen = Math.max(list.size(), maxLen);
        }
        return maxLen;
    }
}