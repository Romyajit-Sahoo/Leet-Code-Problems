import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

class Solution {

    public List<Integer> findDuplicates(int[] nums) {
        HashSet<Integer> map = new HashSet<>();
        List<Integer> list = new ArrayList<>();
        for (int num : nums) {
            if (map.contains(num)) {
                list.add(num);
            } else {
                map.add(num);
            }
        }
        return list;
    }
}