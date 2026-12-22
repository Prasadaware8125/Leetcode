class Solution {
    public int minDeletion(String s, int k) {
        int[] count = new int[26];
        int dist = 0;
        for( int i = 0 ; i < s.length() ; i++ ) {
            if( count[s.charAt(i)-'a'] == 0 ) dist++;
            count[s.charAt(i)-'a']++;
        }

        Arrays.sort(count);
        
        int d = dist - k;
        if( d <= 0 ) return 0;
        int sum = 0, ct = 0;
        for( int i = 0 ; i < 26 ; i++ ) {
            if( count[i] > 0 && ct < d ) {
                sum += count[i];
                ct++;
            }
        }
        return sum;
    }
}