import java.util.Scanner;
public class reverse {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int Num=sc.nextInt();
        check(Num);
        sc.close();
    }
    public static void check(int Num){
        int rev=0;
        int digit=0;
        while(Num>0){
            digit=Num%10;
            rev=rev*10+digit;
            Num/=10;
        }
        System.out.println("The reverse of our number is:"+rev);
    }
}
