public class RemoveDuplicates {

    public int removeDuplicates(int[] nums) {
        // Edge case: empty array
        if (nums.length == 0) return 0;
        int i = 0;
        for (int j = 1; j < nums.length; j++) {
            if(nums[i]!=nums[j]){
                i++;
                nums[i]=nums[j];
            }
        }
        return i+1;
    }

    public static void main(String[] args) {
        RemoveDuplicates obj = new RemoveDuplicates();

        // Test 1
        int[] test1 = {1, 1, 2};
        int len1 = obj.removeDuplicates(test1);
        System.out.print("Test 1: Length = " + len1 + ", Array = [");
        for (int i = 0; i < len1; i++) {
            System.out.print(test1[i] + (i < len1-1 ? ", " : ""));
        }
        System.out.println("]");  // Expected: Length = 2, Array = [1, 2]

        // Test 2
        int[] test2 = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int len2 = obj.removeDuplicates(test2);
        System.out.print("Test 2: Length = " + len2 + ", Array = [");
        for (int i = 0; i < len2; i++) {
            System.out.print(test2[i] + (i < len2-1 ? ", " : ""));
        }
        System.out.println("]");  // Expected: Length = 5, Array = [0, 1, 2, 3, 4]

        // Test 3
        int[] test3 = {1, 2, 3, 4, 5};
        int len3 = obj.removeDuplicates(test3);
        System.out.print("Test 3: Length = " + len3 + ", Array = [");
        for (int i = 0; i < len3; i++) {
            System.out.print(test3[i] + (i < len3-1 ? ", " : ""));
        }
        System.out.println("]");  // Expected: Length = 5, Array = [1, 2, 3, 4, 5]

        // Test 4
        int[] test4 = {1, 1, 1, 1, 1};
        int len4 = obj.removeDuplicates(test4);
        System.out.print("Test 4: Length = " + len4 + ", Array = [");
        for (int i = 0; i < len4; i++) {
            System.out.print(test4[i] + (i < len4-1 ? ", " : ""));
        }
        System.out.println("]");  // Expected: Length = 1, Array = [1]
    }
}
