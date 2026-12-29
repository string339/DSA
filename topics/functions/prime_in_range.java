import java.util.Scanner;
public class prime_in_range{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        check(a,b);
    }
    public static void check(int a ,int b){
        
        for(int i=a;i<=b;i++){
            if(i<2){
                continue;
            }
                  int count=0;
            for(int j=2;j<=Math.sqrt(i);j++){
                if(i%j==0){
                    count++;
                    break;}
                }
                if(count==0){
                    System.out.println(i+" ");
            }
        }

    }
}
    
