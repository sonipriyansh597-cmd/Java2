// -------------------Static Data Member and Static Member Function.--------------

/* Staic data member object ka nahi class ka part hote hai, isilye niche object
   usse use kar sakta hai,isko alag rakha jata hai, UNIQUE hota hai
   Ex- Sare students ke liye college name same rahega 
*/

/*class student{
    int roll;
    String name;
    static  String college = "SRCEM";
    
    student( int x, String y){               /*--- Parameterized Constuctor ----
        roll = x;
        name = y;
    }
    void display(){
        System.out.println("Roll No: "+roll + ",  Name: "+name + ",  College Name: "+college);
    }
}
class staticmembers{
    public static void main(String[] args){
        student aa = new student(79, "Priyansh Soni");
        student bb = new student(80,"Riya Chanderiya");
        aa.display();
        bb.display();
    }
}*/







// Static Member Function bhi class ka part hota hai, object ka nahi. Static Member Function        can used only static data member.

// Iss wale program me college name change hai, Ye static member function ki wajah se kar paye.



class student {
    int roll;
    String name;
    static String college = "SRCEM";

    student(int x, String y) {                       /*--- Parameterized Constuctor */
        roll = x;
        name = y;
    }

    void display() {
        System.out.println("Roll No: " + roll + ",  Name: " + name + ",  College Name: " + college);
    }

    static void change() {
        college = "SRIIT";
    }
}

class staticmembers {
    public static void main(String[] args) {
        student aa = new student(79, "Priyansh Soni");
        student bb = new student(80, "Riya Chanderiya");
        student.change();
        aa.display();
        bb.display();
    }
}