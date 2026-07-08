public class SecondLargest {
    public int findSecondLargest(int[] nums){
        int largest=Integer.MIN_VALUE;
        int secondLargest=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>largest){
                secondLargest=largest;
                largest=nums[i];
            }
            else if(nums[i]>secondLargest & nums[i]!=largest){
                secondLargest=nums[i];
            }
        }

        //  Check if we found a valid second largest
        if (secondLargest == Integer.MIN_VALUE) {
            return -1;
        }
        return secondLargest;
    }
    public static void main(String[] args) {
        SecondLargest obj = new SecondLargest();

        // Test all 5 cases Passed
        int[] test1 = {12, 35, 1, 10, 34, 1}; //34 Passed
        System.out.println("Test 1: " + obj.findSecondLargest(test1)); // 34

        int[] test2 = {10, 10, 10}; //Not passed
        System.out.println("Test 2: " + obj.findSecondLargest(test2)); // -1

        int[] test3 = {10, 5, 10}; //Passed
        System.out.println("Test 3: " + obj.findSecondLargest(test3)); // 5

        int[] test4 = {7}; //Not passed
        System.out.println("Test 4: " + obj.findSecondLargest(test4)); // -1

        int[] test5 = {5, 3}; //Passed
        System.out.println("Test 5: " + obj.findSecondLargest(test5)); // 3
    }
}
