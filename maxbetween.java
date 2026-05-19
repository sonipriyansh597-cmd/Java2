// Java program to find the maximum numbers between three numbers.

import java.util.Scanner;
class maxbetween{
    public static void main(String[] args){
        int a,b,c;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Number:");
        a = sc.nextInt();

        System.out.print("Enter Second Number:");
        b = sc.nextInt();

        System.out.print("Enter Third Number:");
        c = sc.nextInt();

        if(a>b && a>c)
            System.out.println("Maximum No. is- " +a);
        else if (b>a && b>c) {
            System.out.println("Maximum No. is- " +b);
        }
        else
            System.out.println("Maximum No. is- " +c);

        sc.close();

    }
}