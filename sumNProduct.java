// Java program to find the sum of even and product of odd digits.

import java.util.Scanner;
class sumNProduct{
    public static void main(String[] args){
        int n, sum= 0, pro= 1, digit;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        n = sc.nextInt();

        while(n>0){
            digit = n % 10;
            if(digit % 2 == 0)
                sum = sum + digit;
            else
                pro = pro * digit;

            n = n/10;
        }
        System.out.println("The sum is= " +sum + "\nThe pro is= " +pro);
    }
}