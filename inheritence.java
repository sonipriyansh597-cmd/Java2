// Inheritence - Child class apne parent class ki properties ko inherit(access) kar leta hai.
// Coditup ka program hai.

/*
import java.util.Scanner;
class A{
    int a,b;
    void input(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        a = sc.nextInt();
        System.out.print("Enter second number: ");
        b = sc.nextInt();
    }
    // void add(){
    //     System.out.print("Sum is: " +(a+b));
    // }
}
class B extends A{
    // int c;
    // void getdata(){
    // Scanner sc = new Scanner(System.in);
    // System.out.print("Enter the value of c: ");
    // c = sc.nextInt();
    // }
    void display(){
        System.out.print("The final sum is:  " +(a+b));
    }
}
public class inheritence{
    public static void main(String[] args){
        B obj = new B();
        obj.input();
        // obj.getdata();
        obj.display();
    }
}
*/



//  Ye Chatgpt ka code hai.



class Animal{
    void eat(){
        System.out.print("Eating...");
    }
}
class Dog extends Animal{
    void dog(){
        System.out.print("Barking...");
    }
}
class inheritence1{
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.dog();
    }
}



//  Ye bhi Chatgpt ka code hai.



class Person{
    String name = "Priyansh Soni";
    void show(){
        System.out.print("Name: " +name);
    }
}
class Student extends Person{
    String roll = "0904CS221079";
    void show1(){
        System.out.print("\nRoll no: " +roll);
    }
}
class inheritence{
    public static void main(String[] args){
        Student obj = new Student();
        obj.show();
        obj.show1();
    }
}