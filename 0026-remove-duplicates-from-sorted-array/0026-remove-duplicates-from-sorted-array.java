class Solution {

    public int removeDuplicates(int[] nums) {
        int slow = 0, fast = 1;
        int count;
        if (nums.length < 1) {
            return  1;
        }  
        while(fast < nums.length) {
            if (nums[slow] == nums[fast]) {
                fast++;
            } else {
                nums[slow + 1] = nums[fast];
                slow++;
                fast++;
                
            }
        }
        count = slow + 1 ;
        return  count ;
    }
}
