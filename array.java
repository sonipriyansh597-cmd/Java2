// Arrray is a collection of similar type of data. We can store multiple value of similar type of data.
// Array declare karne ka syntax --  int a[] = new int[6];

  
/*
import java.util.Scanner;
class array{
    public static void main(String[] args) {
        int a[] = new int[6];
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 6; i++) {
            System.out.print("Enter numbers: ");
            a[i] = sc.nextInt();
        }
        System.out.println("Your Array is: ");
        for (int i = 0; i < 6; i++)
            System.out.print(a[i] + " ");
    }
}
    




// Without Scanner wala program yani ki simple wala  / bina input wala

/*
class array{
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        for(int i=0; i< arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
    */





// Java program to find the sum of array.              codeitup


import java.util.Scanner;
class array1{
    public static void main(String[] args){
        int size, i, sum=0;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");                     /* Array ka Size */
        size = sc.nextInt();
        
        int arr[] = new int [size];

        for(i=0; i < size; i++){
            System.out.print("Enter numbers of array: ");            /* Input,  ham daalege */
            arr[i] =  sc.nextInt();
        }
        for(i=0; i < size; i++)                                           /* Sum hoga */
            sum = sum + arr[i];

        System.out.println("The sum is: " + sum);
    }
}