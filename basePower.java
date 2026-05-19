// Java program to find the answer of Base and Power. x^y


import java.util.Scanner;
class basePower {
    public static void main(String args  []){
        Scanner sc = new Scanner(System.in);
        int x, y, pro = 1;

        System.out.print("Enter base: ");
        x = sc.nextInt();
        System.out.print("Enter Power: ");
        y = sc.nextInt();

        while( y > 0){
            pro = pro * x;
            y--;
        }
        System.out.println("Your Value is: " +pro);
    }
}