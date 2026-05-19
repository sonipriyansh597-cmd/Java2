import java.util.Scanner;
class sumOf5{
    public static void main(String[] args){
        int i, n, add=0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n:");
        n = sc.nextInt();

        i=1;
        while (i<=n) {
            add = add+1;
            i = i+1;
            System.out.println("Addition is: " +add);
        }
        
    }
}
