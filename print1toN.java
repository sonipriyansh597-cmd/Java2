//Java program to print the number 1 to N.

import java.util.Scanner;
class print1toN{
    public static void main(String[] args){
        int i,n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number upto you want to print:");
        n = sc.nextInt();
        
        i = 1;
        while (i<=n) {
            System.out.println(i);
            i = i+1;
        }
        sc.close();
    }
}
