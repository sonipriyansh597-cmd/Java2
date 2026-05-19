// Linear Search and binary search in java are used to find the position of a specific element in an array.public class array1

// linear seaerch ka program hai bina input ke yani ki simple wala program.
// linear search ka time complexity O(n) hota hai. 
// Bina Scanner ka hai

/*
class Searching{
    public static void main(String[] args){
        int[] arr = {3,9,2,5,4,5};
        int key = 9;                                    
        int flag = 0;                                  /* flag ki jagah ham 'boolean found = true;' kar sakte hai 
        for(int i=0; i<arr.length; i++){
            if(arr[i] == key){
                System.out.println("Element found at index: " +i);
                flag =  1;                             /* yaha pe flag hata ke 'found = true;' aajaega 
                break;
            }
        }
        if(flag == 0){                                 /* yaha pe '!found' aaega,       tab ye program boolen wala ban jaega  No int
            System.out.println("Element not found in the array.");
        }
    }
}
*/

// scanner wala codeitup ka

import java.util.Scanner;

class linear {
    int a[] = new int[5];
    int key;

    void input() {
        Scanner sc = new Scanner(System.in);
        int i;
        for (i = 0; i < 5; i++) {
            System.out.print("Enter elements of array: ");
            a[i] = sc.nextInt();
        }
        System.out.print("Enter number to search: ");
        key = sc.nextInt();
    }

    void search() {
        int i, flag = 0, position = -1;
        for (i = 0; i < 5 && flag == 0; i++) {
            if (a[i] == key)
                flag = 1;
            position = i + 1;
        }
        if (flag == 1)
            System.out.print("Number found at " +position);
        else
            System.out.print("Number not found");
    }
}

class Searching {
    public static void main(String[] args) {
        linear obj = new linear();
        obj.input();
        obj.search();
    }
}