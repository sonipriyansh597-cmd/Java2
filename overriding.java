/* -- Same name function ki wajah se overriding error aa rha hai */



class A{
    void message(){
        System.out.print("This is Base class.");
    }
}
class B extends A{
    @Override
    void message(){
        System.out.println("This is Derived class.");
    }
}
class overriding{
    public static void main(String[] args){
        B obj = new B();
        obj.message();
    }
}

