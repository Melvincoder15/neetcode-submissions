class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int totalSum=0;
        int count=0;
        map.put(0,1);
        for (int i = 0; i < nums.length; i++) {
            totalSum+=nums[i];
            int remove = totalSum-k;
            if(map.containsKey(remove)){
                count+= map.get(remove);
            }
            map.put(totalSum, map.getOrDefault(totalSum, 0) + 1);
        }
        return count;
    }
}