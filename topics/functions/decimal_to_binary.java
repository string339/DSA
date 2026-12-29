import java.util.Scanner;
public class decimal_to_binary{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int Num=sc.nextInt();
        sc.close();
        check(Num);

    }
    public static void check(int Num){
        int pow=0;
        int actual=Num;
        int bin=0;
        int digit=0;
        while(Num>0){
            digit=Num%2;
            bin=bin+digit*(int)Math.pow(10,pow);
            pow++;
            Num/=2;

        }
        System.out.println("The binary number for : "+ actual + " is : "+bin);
        return;
    }
}