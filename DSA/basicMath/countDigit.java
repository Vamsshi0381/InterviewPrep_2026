package basicMath;

class countDigit {
    public int countDigits(int num) {
        int count=0;
        if(num==0) return 1;
        while(num>0){
            count=count+1;
            num=num/10;
        }
        return count;
    }
}
class Main {
    public static void main(String[] args) {
        int n = 6678;

        /* Creating an instance of
        Solution class */
        countDigit sol = new countDigit();

        // Function call to get count of digits in n
        int ans = sol.countDigits(n);
        System.out.println("The count of digits in the given number is: " + ans);
    }
}