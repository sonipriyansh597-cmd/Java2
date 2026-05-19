//  final keyword is used to restrict the user. It can be used with variable, method and class. A final variable cannot be changed once it is initialized. A final method cannot be overridden by any subclass. A final class cannot be inherited by any 

class Finals {
    public static void main(String[] args){
        int a = 10;
        final int b = 20;
        a = 30;
        
        System.out.print("Value of a: " + a + "\nValue of b: " + b);

    }
}


// Final class cannot be inherited by any other class. It is used to restrict the user from inheriting the class. It is used to prevent the user from modifying the class. It is used to prevent the user from overriding the methods of the class. 



final class finals{
    void display(){
        System.out.print("This is a final class.");
    }
}
class finall extends finals{

}