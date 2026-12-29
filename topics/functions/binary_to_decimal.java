import java.util.Scanner;
public class binary_to_decimal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int binNum=sc.nextInt();
        int myNum=binNum;
        convert(binNum,myNum);
    }
    public static void convert(int binNum,int myNum){
        int pow=0;
        int decNum=0;
        while(binNum>0){    
            int lastDigit=binNum%10;
            decNum=decNum+lastDigit*(int)Math.pow(2,pow);
            pow++;
            binNum/=10;
        }     
        System.out.println("Decimal number of binary:"+myNum+" is :"+decNum);
        return;
       }
    
}
