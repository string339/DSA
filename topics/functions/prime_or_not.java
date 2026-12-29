import java.util.Scanner;
class prime_or_not{
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in); 
     int n=sc.nextInt();   
    if(check(n)){
        System.out.println("It is a prime number");
    }
        else{
            System.out.println("It is not a prime number");
        }
    
    }
    public static boolean check(int n){
        boolean isPrime=true;   
        for(int i=2;i<Math.sqrt(n);i++){
            if(n%i==0){
                isPrime=false;
            }
        }
        return isPrime;
    }
}
