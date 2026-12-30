class Solution {
  public boolean canAliceWin(int[] nums) {
    int onedigit = 0, twodigit = 0;
    for (int i = 0; i < nums.length; i++) {
      if (nums[i] < 10) {
        onedigit = onedigit + nums[i];
      } else {
        twodigit = twodigit + nums[i];

      }
    }
    if (onedigit > twodigit || twodigit > onedigit) {
      return true;
    }
    return false;
  }
}