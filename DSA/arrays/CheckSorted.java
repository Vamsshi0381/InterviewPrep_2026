public class CheckSorted {

    public boolean isSorted(int[] nums) {
        // Your solution here
        boolean sorted = true;
        for (int i = 0; i < nums.length-1; i++) {
            if(nums[i]>nums[i+1]){
                sorted = false;
                break;

            }
        }
      if(sorted){
          return true;
      }
      return false;

    }

    public static void main(String[] args) {
        CheckSorted obj = new CheckSorted();

        int[] test1 = {1, 2, 3, 4, 5};
        System.out.println("Test 1: " + obj.isSorted(test1)); // true

        int[] test2 = {1, 2, 2, 3, 4};
        System.out.println("Test 2: " + obj.isSorted(test2)); // true

        int[] test3 = {5, 4, 3, 2, 1};
        System.out.println("Test 3: " + obj.isSorted(test3)); // false

        int[] test4 = {1, 3, 2, 4};
        System.out.println("Test 4: " + obj.isSorted(test4)); // false

        int[] test5 = {1};
        System.out.println("Test 5: " + obj.isSorted(test5)); // true

        int[] test6 = {1, 2, 3, 3, 3, 4};
        System.out.println("Test 6: " + obj.isSorted(test6)); // true
    }
}
