class Solution {
    public char shift(char x, char y) {
        int num = y - '0';
        return (char)(x + num);
    }
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for( int i = 0 ; i < s.length() ; i++ ) {
            char curr = s.charAt(i);
            if( Character.isDigit(curr) ) {
                sb.append(shift(s.charAt(i-1), curr));
            } else {
                sb.append(curr);
            }
        }
        return sb.toString();
    }
}