public class Q6 {

    public static boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }
        if (num == 2) {
            return true;
        }
        if (num % 2 == 0) {
            return false;
        }
        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static int reverseNumber(int num) {
        int reversed = 0;
        while (num > 0) {
            reversed = reversed * 10 + (num % 10);
            num /= 10;
        }
        return reversed;
    }

    public static boolean isPalindromicPrime(int num) {
        return isPrime(num) && (num == reverseNumber(num));
    }

    public static boolean isEmirp(int num) {
        int reversed = reverseNumber(num);
        return isPrime(num) && isPrime(reversed) && (num != reversed);
    }

    public static void main(String[] args) {
        int palCount = 0;
        int current = 2;
        System.out.println("First 20 Palindromic Primes:");
        while (palCount < 20) {
            if (isPalindromicPrime(current)) {
                System.out.print(current + (palCount < 19 ? " " : "\n"));
                palCount++;
            }
            current++;
        }

        int emirpCount = 0;
        current = 2;
        System.out.println("\nFirst 20 Emirps:");
        while (emirpCount < 20) {
            if (isEmirp(current)) {
                System.out.print(current + (emirpCount < 19 ? " " : "\n"));
                emirpCount++;
            }
            current++;
        }
    }
}