class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        int left=0;
        int maxLen=0;
        int maxf=0;
          for (int i = 0; i < s.length(); i++) {                
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
            maxf= Math.max(maxf,map.get(s.charAt(i)));
           while((i-left+1)-maxf > k) {
                map.put(s.charAt(left), 
                map.getOrDefault(s.charAt(left),0)-1);
                left++;
            }
            maxLen = Math.max(maxLen, i - left + 1);

        }
        return maxLen;
    }
}
