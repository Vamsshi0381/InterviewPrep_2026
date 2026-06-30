import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public int[] twoSum(int[] nums, int target) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complete = target - nums[i];

            if (map.containsKey(complete)) {
                return new int[]{map.get(complete), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{};
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};

        int[] res = new TwoSum().twoSum(nums, 9);

        System.out.println(Arrays.toString(res));
    }
}