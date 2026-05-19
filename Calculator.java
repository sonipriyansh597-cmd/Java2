// Java program to make a simple calculator.

import java.util.Scanner;
class Calculator{
    public static void main(String[] args){
        int a, b, ch;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First number:");
        a = sc.nextInt();
        System.out.print("Enter Second number:");
        b = sc.nextInt();

        System.out.print("Please select your choice: 1-> Add, 2->Sub, 3-> Multi, 4-> Div,\nEnter Your Choice:");
        ch = sc.nextInt();
        
        if (ch==1)
            System.out.println("Addition is: " +(a+b));
        else if (ch==2) {
            System.out.println("Subtraction is: " +(a-b));
        }
        else if (ch==3) {
            System.out.println("Multiplication is: " +(a*b));
        }
        else if (ch==4) {
            System.out.println("Divison is: " +(a/b));
        }
        else
            System.out.println("Invalid Choice");

        sc.close();
    }
}
