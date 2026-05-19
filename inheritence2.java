//      Multilevel Inheritence -- when a class is inherited by another class and this another class is 
//      inherited by another class, is called multilevel inheritence.


/*
import java.util.Scanner;

class A {
    int a;

    void input1() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        a = sc.nextInt();
    }
}

class B extends A {
    int b;

    void input2() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter second number: ");
        b = sc.nextInt();
    }
}

class C extends B {
    void add() {
        System.out.print("The sum is: " + (a + b));
    }
}

class inheritence2 {
    public static void main(String[] args) {
        C c = new C();
        c.input1();
        c.input2();
        c.add();
    }
}
*/


// -------------------------------------------------------------------------------------


class practice {
    void show() {
        System.out.print("The price of this mobile is: ");
    }

    int add(int a,int b) {
        return a+b;
    }
    public static void main(String[] args){
        practice obj = new practice();
        obj.show();
        int rupees = obj.add(100,200);
    }
}
