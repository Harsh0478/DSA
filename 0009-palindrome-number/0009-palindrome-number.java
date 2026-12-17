class Solution {
    public boolean isPalindrome(int x) {
        int rev = 0;
        int lastdigit;
        int value = x;

        while (value > 0) {
            lastdigit = value % 10;
            value = value / 10;
            rev = rev * 10 + lastdigit;
        }

        if (x != rev) {
            return false;
        }
        return true;
    }
}