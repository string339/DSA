import java.util.Scanner;
public class sum_of_number {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int num=sc.nextInt();
        sc.close();
        System.out.println("The sum of the number is :"+add(num));
    }
    public static int add(int num){
        num=(int)Math.abs(num);
        int x=0;
        while(num>0){
        int digit=num%10;
        x=x+digit;
        num/=10;
        }
        return x;
    }
}
