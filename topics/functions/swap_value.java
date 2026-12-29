//this is call by value and here the changing in the variables in the function doesn't highlight in the main function as it is only making a copy in the function .
public class swap_value {
    public static void swap(int n1,int n2){
        int n3;
        n3=n1;
        n1=n2;
        n2=n3;
    }
    public static void main(String[] args) {
     int a=5,b=10;
     swap(a,b);   
     System.out.println("Value of a:"+a+"\n"+"Value of b:"+b);
    }

}
