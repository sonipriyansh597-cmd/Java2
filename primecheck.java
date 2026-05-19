// Java program to find prime or not with the help of class and object.          (without Scanner)

class primecheck {
    void checkPrime(int n){
        int count = 0;

        for( int i=1; i<=n; i++){
            if(n % i == 0){
                count++;
            }
        }
        if(count==2)
            System.out.print("Prime Number");
        else
            System.out.print("Not Prime Number");
    }
    public static void main(String[] args){
        primecheck obj = new primecheck();
        obj.checkPrime(8);
    }
    
}