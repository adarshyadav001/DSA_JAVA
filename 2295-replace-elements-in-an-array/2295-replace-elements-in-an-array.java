
import java.util.*;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store number -> index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Process operations
        for (int[] op : operations) {

            int oldValue = op[0];
            int newValue = op[1];

            // Find index of old value
            int index = map.get(oldValue);

            // Replace value in array
            nums[index] = newValue;

            // Update HashMap
            map.remove(oldValue);
            map.put(newValue, index);
        }

        return nums;
    }
}
