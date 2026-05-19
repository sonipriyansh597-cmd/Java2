// Break and continue statement.

/*class breakcontinue{
    public static void main(String [] args){
        int i;
        i = 0;
        while( i <= 10){
            // i =  i+1;
            System.out.println(i);
              i =  i+1; 
            if( i == 5)
                break;
        }
        System.out.println("Exection Done");
    }
}*/


class breakcontinue{
    public static void main(String[] args){
        int i;
        i = 0;
        while(i <= 10){
            i = i+1;
            if( i == 5)
                continue;
            System.out.println(i);
        }
        System.out.println(" Execution done");
    }
}