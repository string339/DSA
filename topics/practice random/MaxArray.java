import java.util.Scanner;
public class MaxArray {    
    public static void main(String[]args){
        int[] arr=new int[5];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements to compare:");
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();
        }
        int x=0;
        int m=arr[0];
        for(int i=0;i<5;i++){
            if(arr[i]>m){
                m=arr[i];
                x=i;
            }
        }
        System.out.println("The biggest element is "+m + " at "+ (x+1)+ " position");
    }
}
