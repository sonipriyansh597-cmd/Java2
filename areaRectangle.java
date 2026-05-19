// Area and Perimter of Rectangle

import java.util.Scanner;
class areaRectangle{
    public static void main(String[] args){

        int length, breadth, area, perimeter;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Length:");
        length = sc.nextInt();

        System.out.print("Enter Breadth:");
        breadth = sc.nextInt();

        area= length*breadth;
        System.out.println("Area of Reatangle is= " +area);

        perimeter= 2*(length+breadth);
        System.out.println("Perimeter of Rectangle is " +perimeter);
        sc.close();
    }
}