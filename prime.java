// Java program to find the number is prime or not.

import java.util.Scanner;
class prime{
    public static void main(String[] args){
        int n, count= 0;
        int i = 1;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number to Check: ");
        n = sc.nextInt();

        while(i<=n){
            if (n % i == 0) {
                count = count + 1;
                i = i+1;
            }
        }
        if (count == 2) {
            System.out.println("Number is Prime.");
        }
        else
            System.out.println("Nummber is not Prime.");
    }
}