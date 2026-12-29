import java.util.Scanner;
public class pallindrome {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the integer:");
        int num=sc.nextInt();
        sc.close();
        if(check(num)){
            System.out.println("The given integer: "+num+" is a pallindrome.");
        }
        else{
            System.out.println("The given integer: "+ num+" is not a pallindrome.");
        }
    }
    public static boolean check(int num){
        int original=num;
        int rev=0;
        int x=0;
        int digit=0;
        while(num>0){
            digit=num%10;
            rev=rev*10+digit;
            num=num/10;;
            
        }
        return original==rev;
    }
}
