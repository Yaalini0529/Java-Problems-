public class SumOfDigits {
    public static void main(String[] args) {
        int n = 5678;
        int sum = 0;

        while (n > 0) {
            int digit = n % 10;
            sum = sum + digit;
            n = n / 10;
        }

        System.out.println("Sum of Digits:" + sum);
    }
}