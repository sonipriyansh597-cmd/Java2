// Codeitup ka hai ye program.
// There are two types of constructor in java. 1- default constructor 2- parameterized constructor
// In C++. 3- is copy constructor

/*   user se 2 number lega
     object banaega
     addition karega
     result print karega
 */ 



import java.util.Scanner;
class constructor{
    int a, b;
    constructor(int x, int y){
        
        a = x;
        b = y;
    }
    void display(){
        int c;
        c = a + b;
        System.out.print("Addition: " + c);
    }
    public static void main(String[] args){
        int m, n;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter First Number: ");
        m = sc.nextInt();
        System.out.print("Enter Second Number: ");
        n = sc.nextInt();

        constructor con = new constructor(m, n);
        con.display();

        sc.close();
    }
}
