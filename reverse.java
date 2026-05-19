// Java program to find the reverse.

import java.util.Scanner;
class reverse{
    public static void main(String[] args){
        int n, rev= 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number you want to reverse: ");
        n  = sc.nextInt();

        while (n>0) {
            rev = (rev*10) + n%10;
            n = n/10;
        }
        System.out.println(rev);
        sc.close();
    }
}