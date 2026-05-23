import java.util.ArrayList;

public class Calculator {

    public static int randomNumber(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min;
    }

    public static int countDigits(int number) {
        int count = 0;

        number = Math.abs(number);

        while (number > 0) {
            count++;
            number /= 10;
        }
        return count;
    }

    public static ArrayList<Integer> getDigits(int number) {
        
        ArrayList<Integer> digits = new ArrayList<>();

        while (number > 0) {
            int digit = number % 10;
            digits.add(0, digit);
            number /= 10;
        }

        return digits;

    }

    public static Boolean isPalindromeNumber(int number) {
        number = Math.abs(number);

        int originalNumber = number;
        int reversedNumber = 0;

        while (number > 0) {
            int digit = number % 10;
            reversedNumber = reversedNumber * 10 + digit;
            number /= 10;

        }

        return originalNumber == reversedNumber;
    }
}

