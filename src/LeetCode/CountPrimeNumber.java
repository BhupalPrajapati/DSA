package LeetCode;

public class CountPrimeNumber {
    public static void main(String[] args) {
        int a = 10;

        // simple method
        //int count = 0;
       /* for(int i = 2; i<=a; i++){
           if(isPrime(i)){
               count++;
           }
        }
        System.out.println(a+ " has prime count is " +count);

    }

    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;

        */

        //most optimised method

        System.out.println("Number of primes less than " + a + ": " + count(a));

    }

    public static int count(int a) {
        int count = 0;
        boolean[] isPrime = new boolean[a];
        if(a<3) return 0;
        for (int i = 2; i < a; i++) {
            if (!isPrime[i]) {
                count++;
                for (int j = i * 2; j < a; j+=i) {
                    isPrime[j] = true;
                }
            }
        }
        return count;
    }

}
