// Java program to find the sum of product

import java.util.Scanner;
class productofdigit{
    public static void main(String[] args){
        int n, pro=1;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number: ");
        n = sc.nextInt();
        while(n>0){
            pro = pro * (n % 10);
            n = n/10;
        }
        System.out.println("Product of Digit is: " +pro);
        sc.close();
    }
}