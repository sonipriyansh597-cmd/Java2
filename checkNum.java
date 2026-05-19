// Java program to find the number is positive/negative/zero.

import java.util.Scanner;
class checkNum{
    public static void main(String[] args){
        int a;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        a = sc.nextInt();
        if (a>0) {
            System.out.println("The Number is Positive.");
        }
        else if (a<0) {
            System.out.println("The Number is Negative.");
        }
        else
            System.out.println("The Number is Zero");
        sc.close();
    }
}