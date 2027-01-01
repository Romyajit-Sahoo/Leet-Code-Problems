class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }
        int temp = x, reverse = 0;

        while (temp != 0) {
            int digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp /= 10;
        }
        while (x != 0) {
            int digit1 = reverse % 10;
            int digit2 = x % 10;
            if (digit1 != digit2) {
                return false;
            }
            x /= 10;
            reverse /= 10;
        }

        return true;

    }
}