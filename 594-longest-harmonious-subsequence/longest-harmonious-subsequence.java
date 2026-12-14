class Solution {
    public int findLHS(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for( int num : nums ) {
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        int maxLen = 0;
        for( int num : nums ) {
            if( map.containsKey(num+1) ) {
                int count = map.get(num) + map.get(num+1);
                maxLen = Math.max(maxLen, count);    
            }
        }
        return maxLen;
    }
}