
import java.util.HashSet;
class Solution {
    public int findDuplicate(int[] nums) {
        int found = 0 ; 
        HashSet<Integer>  dup = new HashSet<>() ;
      for (int i = 0; i < nums.length; i++) {
        if (dup.contains(nums[i])) {
            found = nums[i];
        } 
          dup.add(nums[i]);

      }
     return  found ; 
    }
}