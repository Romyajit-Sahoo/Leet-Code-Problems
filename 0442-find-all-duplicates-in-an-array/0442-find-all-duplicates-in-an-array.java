
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

class Solution {

    public List<Integer> findDuplicates(int[] nums) {
        HashMap<Integer, Integer> duplicate = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        for (int num : nums) {
            duplicate.put(num, duplicate.getOrDefault(num, 0) + 1);
        }
        for (Integer key : duplicate.keySet()) {
                if (duplicate.get(key) == 2) {
                    list.add(key);
                } 
        }
        return  list ;
    }
}
