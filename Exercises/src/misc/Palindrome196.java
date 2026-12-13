package misc;

public class Palindrome196 {

    private static long reverseNumber(long number) {
        long reversedNumber = 0;
        while (number > 0) {
            reversedNumber *= 10;
            reversedNumber += number % 10;
            number /= 10;
        }
        return reversedNumber;
    }

    private static boolean isPalindrome(long num) {
        char[] chars = String.valueOf(num).toCharArray();
        int n = chars.length;
        for (int i = 0; i < n / 2; i++) {
            if (chars[i] != chars[n - i - 1]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        long numMaxSteps = 0;
        int maxSteps = 0;

        for (int i = 1; i <= 100_000; i++) {
            int steps = 0;
            System.out.print(i + ": ");
            long result = i;
            while (!isPalindrome(result)) {
                steps++;
                long reversed = reverseNumber(result);
                System.out.print(result + "+" + reversed + " -> ");
                result += reversed;
                if (result < 0) break; // overflow
            }

            if (isPalindrome(result)) {
                if (steps > maxSteps) {
                    maxSteps = steps;
                    numMaxSteps = i;
                }
                System.out.println(result + " (" + steps + " steps)");
            } else {
                System.out.println("NO SOLUTION!");
            }
        }

        System.out.println("Number with max steps: " + numMaxSteps + "; max steps: " + maxSteps);
    }
}
