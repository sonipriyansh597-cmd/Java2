// Opposite triangle  star pattern.

/* 
import java.util.Scanner;
class pattern3{
    public static void main(String[] args){
        int i,j,s,n;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        n = sc.nextInt();

        for(i=1; i<=n; i++){
            for(s=1; s<=n-i; s++)
                System.out.print(" ");

            for(j=1; j<=i; j++)
                System.out.print("*");

            System.out.println();
        }
    }
}
*/


import java.util.Scanner;
class pattern3{
    public static void main(String[] args){
        int i,j,s,n;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        n = sc.nextInt();

        for(i=1; i<=n; i++){
            for(s=1; s<=n-i; s++)
                System.out.print(" ");

            for(j=1; j<=i; j++)
                System.out.print(i+j);

            System.out.println();
        }
    }
}