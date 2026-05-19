// Java program to find the number is armstrong or not.

import java.util.Scanner;
class armstrong{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n, z, i, pro, digit, sum = 0, count = 0;
        
        System.out.print("Enter number: ");
        n = sc.nextInt();
        
        z = n;
        while (z > 0) {
            count = count + 1;                             /* yaha pe number count kiye hai 3 hai isme (153) */
            n = n/10;
        }
        z = n;
        while (z > 0) {
            digit = z % 10;  pro = 1;                      /* ab teeno digit ka cube nikalna hai
                                                              uske baad add krna hai */
            for ( i = 1; i <= count; i++)
                pro = pro*digit;

            sum = sum + pro;
            z = z/10;
        }
        if (sum == n)
        System.out.println("Armstrong Number");
        else
            System.out.println("Not Armstrong Number");
        sc.close();
            
    }
}