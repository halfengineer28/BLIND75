package ArraysAndHashing;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {
    public boolean hasDuplicate(int[] nums) {
        // BRUTE FORCE WAY IS TO USE 2 LOOPS AND CHECK
        //optimal solution hashset
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < nums.length; i++){
            if (set.contains(nums[i])){
                return true;
            }
            set.add(nums[i]);
        }
        return false;
    }
}
