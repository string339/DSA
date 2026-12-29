import java.util.Scanner;
public class basic_array_with_loop{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of elements:");
        int num=sc.nextInt();
        int marks[]=new int[num];
        for(int i=0;i<marks.length;i++){
            System.out.println("The marks for "+(i+1)+" subject is :");
            marks[i]=sc.nextInt();
        }
       
        System.out.println("The given marks are:");
        for(int i=0;i<marks.length;i++){
            System.out.println("Marks for "+(i+1)+" subject is : "+ marks[i]);
        }
        update(marks,sc);
         sc.close();
    }
    public static void update(int marks[],Scanner sc){
       System.out.println("Enter the updated marks:");
        for(int i=0;i<marks.length;i++){
            System.out.println("New marks for: "+(i+1)+" subject is : ");
            marks[i]=sc.nextInt();
    }
     System.out.println("The updated marks are:");
     for(int i=0;i<marks.length;i++){
        System.out.println("Updated marks for "+(i+1)+" subject is : "+marks[i]);
     }
}
}