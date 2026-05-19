// Addition of two numbers with the help of class and object.

/*
import java.util.Scanner;
class class_obj{
    int a, b;
    void  getdata(){                                       /*---getdata ke through a,b ki value leli--- //
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        a = sc.nextInt();
        System.out.print("Enter second number: ");
        b = sc.nextInt();
    }
    void show(){                                       // ----putdata bhi use kar sakte hai, Yaha pe print hoga output---- //
        System.out.print("Sum is: "+(a+b));
    }
    public static void main(String[] args){
        class_obj obj = new class_obj();
        obj.getdata();
        obj.show();
    }
}
*/



//---Parameter passing(value bhejna function me)----      jab ham method ko call krte waqt data dete hai | ye bina scanner ka example hai

class class_obj{
    void add(int a, int b){
        System.out.println("Sum is: " +(a+b));
    }
    public static void main(String[] args){
        class_obj obj = new class_obj();
        obj.add(50,30);
    }
}