package recursion;

 class Factorial {
     public int factorial(int n) {
         if(n<=1) return 1;
         return n * factorial(n-1);
     }
     public static void main(String[] args) {
         Factorial fresult = new Factorial();
         int N = 5; // Example input
         System.out.println("Factorial of " + N + " is " + fresult.factorial(N));
     }
}
