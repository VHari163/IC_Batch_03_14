import java.util.*;

public class Part1_BasicNumbers {

    // 1. Prime check: Brute O(n) | Optimized O(sqrt(n))
    static boolean isPrimeBrute(int n) {
        if (n <= 1) return false;
        for (int i = 2; i < n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    static boolean isPrimeOpt(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; (long) i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // 2. Palindrome number: Brute reverse & compare O(d) | Optimized compare outer digits O(d)
    static boolean isPalindromeBrute(int n) {
        if (n < 0) return false;
        int temp = n, rev = 0;
        while (temp > 0) {
            rev = rev * 10 + (temp % 10);
            temp /= 10;
        }
        return rev == n;
    }

    static boolean isPalindromeOpt(int n) {
        if (n < 0) return false;
        int divisor = 1;
        while (n / divisor >= 10) divisor *= 10;
        while (n != 0) {
            int first = n / divisor;
            int last = n % 10;
            if (first != last) return false;
            n = (n % divisor) / 10;
            divisor /= 100;
        }
        return true;
    }

    // 3. Sum of digits: Brute via String O(d) | Optimized via % 10 and / 10 O(d)
    static int digitSumBrute(int n) {
        String s = Integer.toString(Math.abs(n));
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            sum += s.charAt(i) - '0';
        }
        return sum;
    }

    static int digitSumOpt(int n) {
        n = Math.abs(n);
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    // 4. Largest digit: Brute via array O(d) | Optimized on-the-fly O(d)
    static int largestDigitBrute(int n) {
        n = Math.abs(n);
        if (n == 0) return 0;
        int[] digits = new int[10];
        int idx = 0;
        while (n > 0) {
            digits[idx++] = n % 10;
            n /= 10;
        }
        int max = digits[0];
        for (int i = 1; i < idx; i++) {
            if (digits[i] > max) max = digits[i];
        }
        return max;
    }

    static int largestDigitOpt(int n) {
        n = Math.abs(n);
        int max = 0;
        while (n > 0) {
            int d = n % 10;
            if (d > max) max = d;
            n /= 10;
        }
        return max;
    }

    // 5. Armstrong number: Brute array + power loop O(d^2) | Optimized single pass O(d)
    static int powInt(int base, int exp) {
        int res = 1;
        for (int i = 0; i < exp; i++) res *= base;
        return res;
    }

    static boolean isArmstrongBrute(int n) {
        if (n < 0) return false;
        if (n == 0) return true;
        int temp = n, count = 0;
        int[] arr = new int[10];
        while (temp > 0) {
            arr[count++] = temp % 10;
            temp /= 10;
        }
        int sum = 0;
        for (int i = 0; i < count; i++) {
            sum += powInt(arr[i], count);
        }
        return sum == n;
    }

    static boolean isArmstrongOpt(int n) {
        if (n < 0) return false;
        int digits = (n == 0) ? 1 : (int) Math.floor(Math.log10(n)) + 1;
        int temp = n, sum = 0;
        while (temp > 0) {
            sum += powInt(temp % 10, digits);
            temp /= 10;
        }
        return sum == n;
    }

    public static void main(String[] args) {
        System.out.println(isPrimeBrute(29) + " " + isPrimeOpt(29));
        System.out.println(isPalindromeBrute(1221) + " " + isPalindromeOpt(1221));
        System.out.println(digitSumBrute(987) + " " + digitSumOpt(987));
        System.out.println(largestDigitBrute(5938) + " " + largestDigitOpt(5938));
        System.out.println(isArmstrongBrute(153) + " " + isArmstrongOpt(153));
    }
}
