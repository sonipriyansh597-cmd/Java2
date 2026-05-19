// java program to find the maximum between two numbers.

import java.util.Scanner;
class maximum{
    public static void main(String[] args){
        int a, b;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Number:");
        a =  sc.nextInt();

        System.out.print("Enter Second Number:");
        b = sc.nextInt();

        if(a>b)
            System.out.println("Maximum Number is=" +a);
        else
            System.out.println("Maximum Number is=" +b);
        sc.close();

   } 
}