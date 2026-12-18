// class Solution {
//     public void rotate(int[] nums, int k) {
//         int left = 0, right = nums.length - 1;
//         for (int i = 0; i < k; i++) {
//             while (left < right) {
//                 int temp = nums[right];
//                 nums[right] = nums[left];
//                 nums[left] = temp;
//                 left++;
//             }
//             left = 0;
//             right = nums.length - 1;
//         }
//     }
// }


class Solution {
    static void reverse(int[] nums, int left, int right) {

        while (left < right) {

            int temp = nums[right];
            nums[right] = nums[left];
            nums[left] = temp;
            left++;
            right--;

        }
    }

    public void rotate(int[] nums, int k) {
        k = k % nums.length;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);

    }
}
