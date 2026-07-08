package recursion;

 class PrintNnaturealNumbers {

     public  int  countDigits(int num) {
         if(num==0) return 0;
         return num+countDigits(num-1);
     }
    public static void main(String[] args) {
        PrintNnaturealNumbers solution = new PrintNnaturealNumbers();
        int N = 10; // Example input
        System.out.println("Sum of first " + N + " numbers is " + solution.countDigits(N));
    }
}

