// Java program to find the sum of digits.

import java.util.Scanner;
class sumOfDigits{
    public static void main(String[] args){
    int n, sum= 0;
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter the digits: ");
    n = sc.nextInt();
    while(n>0){
        sum = sum + n % 10;
        n = n/10;
    }
    System.out.println("The sum of digits is: " +sum);
    sc.close();
    }
}