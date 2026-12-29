import java.util.Scanner;
public class linearSearch {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int a[]={4,3,7,1,2};
        System.out.println("Enter the key:");
        int key=sc.nextInt();
        int index=array(a,key);
        if(index==-1){
                  System.out.println("The number: "+key+" is not present");
        }
        else{
            System.out.println("The number "+key+" is present at index: "+index+1);
        }
        
    }
    public static int array(int a[],int key){
        for(int i=0;i<a.length;i++){
            if(a[i]==key){
                return i;
            }
        }
        return -1;
    }
}
