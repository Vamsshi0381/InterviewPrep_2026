
public class LargestElement {
    public int LaargeElement(int[] nums){

        int Largest=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]>Largest){
                Largest=nums[i];
            }
        }
        return Largest;
    }
    public static void main(String[] args) {
        LargestElement obj = new LargestElement();
        int[] nums = {-3, -2, -1,-5};
        System.out.println(obj.LaargeElement(nums));
    }
}
