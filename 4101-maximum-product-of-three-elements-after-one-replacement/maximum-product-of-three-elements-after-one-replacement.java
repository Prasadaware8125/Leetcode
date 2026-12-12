class Solution {
    public long maxProduct(int[] nums) {
        // int neg = 0, pos = 0, zer = 0;
        // for( int num : nums ) {
        //     if( num > 0 ) {
        //         pos++;
        //     } else if( num < 0 ) {
        //         neg++;
        //     } else {
        //         zer++;
        //     }
        // }
        // if( neg > 0 && neg % 2 == 0 ) {

        // }
        long max1 = Integer.MIN_VALUE;
        long max2 = Integer.MIN_VALUE;

        for( int num : nums ) {
            int curr = Math.abs(num);
            if( max1 < curr ) {
                max2 = max1;
                max1 = curr;
            } else if( max2 < curr ) {
                max2 = curr;
            }
        }
        return max1 * max2 * 100000;
    }
}