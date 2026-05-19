// Java program to print a table.

import java.util.Scanner;
class table{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int i, j = 1;

        System.out.print("Enter the number to print the table: ");
        i = sc.nextInt();

        for(j=1; j<=10; j++){
            System.out.println(i*j);
        }
    }
}

/*   
(j<=10){
System.out.println(i*j);
j = j+1;
}  
*/ 