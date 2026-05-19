// Java program for palindrome number.

import java.util.Scanner;
class palindrome{
    public static void main(String[] args){
        int n, rev=0, z;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number: ");
        n = sc.nextInt();
        z = n;

        while(n>0){
            rev = rev * 10 + n % 10;
            n = n/10;
        }
        if(rev == z)
            System.out.println("The number is palindrome");
        else
            System.out.println("Not palindrome");
    }
}