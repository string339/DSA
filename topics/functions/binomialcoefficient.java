import java.util.Scanner;
public class binomialcoefficient {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int r=sc.nextInt();
        System.out.println("The binomial coeffient is: "+bc(n,r));

    }
    public static int fact(int n1){
        int fact=1;
        int i=1;
        while (i<=n1) {
            fact=fact*i ;
            i++;
        }
        return fact;
    }
    public static int bc(int n,int r){
        return fact(n)/(fact(r)*fact(n-r));
    }
}
