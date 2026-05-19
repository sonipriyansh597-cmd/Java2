// Java program to find factorial.

import java.util.Scanner;
class factorial{
    public static void main(String[] args){
        int n, fact = 1;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number: ");
        n = sc.nextInt();

        while (n>=1) {
            fact = fact * n;
            n = n-1;
        }
        System.out.println("Factorial is: " +fact);
        sc.close();
    }
}