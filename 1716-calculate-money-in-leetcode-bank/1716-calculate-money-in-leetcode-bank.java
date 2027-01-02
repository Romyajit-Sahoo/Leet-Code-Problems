class Solution {
    public int totalMoney(int n) {
        int val = 1, i = 1, itrate = 1;
        int sum = 0;

        while (val <= n) {

            sum = sum + i;
            i++;
            if (val % 7 == 0) {
                i = itrate + 1;
                itrate++;
            }

            val++;
        }
        return sum;
    }
}