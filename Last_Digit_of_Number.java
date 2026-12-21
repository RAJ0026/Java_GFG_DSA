//Given an integer n. Write a program to print the last digit of n with negative number.

import java.util.*;

class Last_Digit_of_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // code here
        int lastDigit = Math.abs(n % 10);
        System.out.println(lastDigit);
        sc.close();
    }
}