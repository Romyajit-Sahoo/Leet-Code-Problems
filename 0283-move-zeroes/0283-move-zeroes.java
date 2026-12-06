
class Solution {
    public void moveZeroes(int[] nums) {
        int low = 0  , fast = 0  ;
        while (fast < nums.length) {

            if (nums[fast] == 0) {
                 
                fast++;
            } else {
                nums[low] = nums[fast];
                low ++;
                fast++;
            }

        }

        while (low < nums.length) {
            nums[low] = 0;
            low++;
        }
    }
}