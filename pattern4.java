// Decreasing star pattern

/*
import java.util.Scanner;
class pattern4{
    public static void main(String[] args){
        int i,j,n,s;     
        Scanner sc = new Scanner(System.in);                       /* s for blank space 

        System.out.print("Enter number of rows: ");              
        n = sc.nextInt();

        for(i=1; i<=n; i++){
            for(s=1; s<i; s++)
                System.out.print(" ");
            for(j=1; j<=n+1-i; j++)
                System.out.print("*");
            System.out.println();
        }
    }
}
*/


// Butterfly Pattern


import java.util.Scanner;
class pattern4 {
    public static void main(String[] args) {
        int n, i, j, s;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        n = sc.nextInt();
        for (i = 1; i <= n; i++) {
            for (j = 1; j <= i; j++)
                System.out.print("*");
            for (s = 1; s <= 2 * (n - i); s++)
            System.out.print(" ");
            for (j = 1; j <= i; j++)
                System.out.print("*");
            System.out.println();
        }
        for(i=n; i>=1; i--){
            for(j=1; j<=i; j++)
                System.out.print("*");
            for(s=1; s<=2*(n-i); s++)
                System.out.print(" ");
            for(j=1; j<=i; j++)
                System.out.print("*");
            System.out.println();
        }
        sc.close();
    }
}



// Rhombus Pattern

/*
import java.util.Scanner;
class pattern4{
    public static void main(String[] args){
        int n, i, j, s;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        n = sc.nextInt();

        for(i=1; i<=n; i++){
            for(s=1; s<=n-i; s++)
                System.out.print(" ");
            for(j=1; j<=n; j++)
                System.out.print("*");
            System.out.println();
        }
    }
}
    */