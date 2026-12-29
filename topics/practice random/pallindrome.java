import java.util.Scanner;
public class pallindrome {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        int temp=n;
        int result=0;
    while(temp!=0){
        int digit=temp%10;
        result=result*10+digit;
        temp/=10;
    }
    if(n==result){
        System.out.println("Pallidrome");
    }
    else{
        System.out.println("NOt a pallindrome");
    }
    }
}
